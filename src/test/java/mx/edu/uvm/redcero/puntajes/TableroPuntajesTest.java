package mx.edu.uvm.redcero.puntajes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TableroPuntajesTest {

    @TempDir
    Path carpeta;

    @Test
    void ordenaYConservaLosDiezMejores() throws PuntajesException {
        TableroPuntajes tablero = new TableroPuntajes(carpeta.resolve("p.json"));
        for (int i = 1; i <= 12; i++) {
            tablero.registrar("J" + i, i * 10);
        }
        List<Puntaje> lista = tablero.leer();
        assertEquals(TableroPuntajes.MAXIMO, lista.size());
        assertEquals(120, lista.get(0).puntos());
    }

    @Test
    void losRecordsSiguenAlVolverAAbrir() throws PuntajesException {
        Path archivo = carpeta.resolve("p.json");
        new TableroPuntajes(archivo).registrar("ANA", 70);
        assertEquals(List.of(new Puntaje("ANA", 70)), new TableroPuntajes(archivo).leer());
    }

    @Test
    void apartaUnArchivoDanado() throws IOException, PuntajesException {
        Path archivo = carpeta.resolve("p.json");
        Files.writeString(archivo, "{esto no es json");
        assertTrue(new TableroPuntajes(archivo).leer().isEmpty());
        assertTrue(Files.exists(carpeta.resolve("p.json.bak")));
    }
}
