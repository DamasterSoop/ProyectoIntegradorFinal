package mx.edu.uvm.redcero.puntajes;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

/** Guarda los récords en un archivo JSON para conservarlos al cerrar el juego. */
public class TableroPuntajes {

    public static final int MAXIMO = 10;
    private static final int LARGO_NOMBRE = 12;
    private static final Logger LOG = Logger.getLogger(TableroPuntajes.class.getName());

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private final Path archivo;

    public TableroPuntajes(Path archivo) {
        this.archivo = archivo;
    }

    /** Devuelve los récords de mayor a menor. Un archivo dañado se aparta como copia .bak. */
    public synchronized List<Puntaje> leer() throws PuntajesException {
        if (Files.notExists(archivo)) {
            return new ArrayList<>();
        }
        try {
            Puntaje[] guardados = gson.fromJson(
                    Files.readString(archivo, StandardCharsets.UTF_8), Puntaje[].class);
            if (guardados == null) {
                return new ArrayList<>();
            }
            return new ArrayList<>(Arrays.stream(guardados)
                    .filter(Objects::nonNull)
                    .filter(p -> p.nombre() != null)
                    .sorted(Comparator.comparingInt(Puntaje::puntos).reversed())
                    .toList());
        } catch (JsonParseException e) {
            apartarArchivoDanado(e);
            return new ArrayList<>();
        } catch (IOException e) {
            throw new PuntajesException("No se pudo leer el tablero", e);
        }
    }

    public synchronized void registrar(String nombre, int puntos) throws PuntajesException {
        List<Puntaje> lista = leer();
        lista.add(new Puntaje(limpiar(nombre), puntos));
        lista.sort(Comparator.comparingInt(Puntaje::puntos).reversed());
        List<Puntaje> mejores = lista.subList(0, Math.min(lista.size(), MAXIMO));
        try {
            Path carpeta = archivo.toAbsolutePath().getParent();
            Files.createDirectories(carpeta);
            // Se escribe aparte y luego se reemplaza, para no dejar el archivo a medias.
            Path temporal = carpeta.resolve(archivo.getFileName() + ".tmp");
            Files.writeString(temporal, gson.toJson(mejores), StandardCharsets.UTF_8);
            Files.move(temporal, archivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new PuntajesException("No se pudo guardar el puntaje", e);
        }
    }

    private void apartarArchivoDanado(JsonParseException causa) throws PuntajesException {
        LOG.log(Level.WARNING, "El tablero está dañado; se guarda una copia .bak", causa);
        try {
            Files.move(archivo, archivo.resolveSibling(archivo.getFileName() + ".bak"),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new PuntajesException("No se pudo recuperar el tablero", e);
        }
    }

    private static String limpiar(String nombre) {
        String limpio = nombre == null ? "" : nombre.trim();
        if (limpio.isEmpty()) {
            return "ANONIMO";
        }
        return limpio.substring(0, Math.min(limpio.length(), LARGO_NOMBRE));
    }
}
