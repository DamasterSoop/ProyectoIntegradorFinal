package mx.edu.uvm.redcero.audio;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import mx.edu.uvm.redcero.logica.Suceso;

/** Música de fondo y efectos. Si el equipo no puede reproducir audio, el juego sigue en silencio. */
public class Sonidos {

    private static final Logger LOG = Logger.getLogger(Sonidos.class.getName());

    private final Map<Suceso, Clip> efectos = new EnumMap<>(Suceso.class);
    private final Clip musica;

    public Sonidos() {
        musica = cargar("musica");
        for (Suceso suceso : Suceso.values()) {
            Clip clip = cargar(suceso.name().toLowerCase(Locale.ROOT).replace("_", ""));
            if (clip != null) {
                efectos.put(suceso, clip);
            }
        }
    }

    public synchronized void reproducir(Suceso suceso) {
        Clip clip = efectos.get(suceso);
        if (clip != null) {
            clip.stop();
            clip.setFramePosition(0);
            clip.start();
        }
    }

    /** Inicia la música en bucle; si ya está sonando no la reinicia. */
    public synchronized void iniciarMusica() {
        if (musica != null && !musica.isActive()) {
            musica.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    public synchronized void detenerMusica() {
        if (musica != null) {
            musica.stop();
        }
    }

    public synchronized void cerrar() {
        detenerMusica();
        if (musica != null) {
            musica.close();
        }
        efectos.values().forEach(Clip::close);
    }

    private static Clip cargar(String nombre) {
        String ruta = "/sonidos/" + nombre + ".wav";
        try (InputStream archivo = Sonidos.class.getResourceAsStream(ruta)) {
            if (archivo == null) {
                LOG.warning(() -> "No se encontró el sonido " + ruta);
                return null;
            }
            try (AudioInputStream audio = AudioSystem.getAudioInputStream(new BufferedInputStream(archivo))) {
                Clip clip = AudioSystem.getClip();
                clip.open(audio);
                return clip;
            }
        } catch (IOException | UnsupportedAudioFileException | LineUnavailableException
                | IllegalArgumentException e) {
            LOG.log(Level.WARNING, e, () -> "No se pudo cargar el sonido " + ruta);
            return null;
        }
    }
}
