package mx.edu.uvm.redcero.tareas;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.event.KeyEvent;
import java.util.Random;

import org.junit.jupiter.api.Test;

class TareaTest {

    @Test
    void cablesSeCompletanEnOrden() {
        TareaCables tarea = new TareaCables(new Random(1));
        tarea.getSecuencia().chars().forEach(tarea::teclaPresionada);
        assertEquals(Tarea.Resultado.COMPLETADA, tarea.getResultado());
    }

    @Test
    void fuegoSeCompletaPulsandoEspacio() {
        Tarea tarea = new TareaFuego();
        for (int i = 0; i < 20; i++) {
            tarea.teclaPresionada(KeyEvent.VK_SPACE);
        }
        assertEquals(Tarea.Resultado.COMPLETADA, tarea.getResultado());
    }

    @Test
    void fugaFallaFueraDeLaZona() {
        Tarea tarea = new TareaFuga();
        tarea.teclaPresionada(KeyEvent.VK_SPACE);
        assertEquals(Tarea.Resultado.FALLADA, tarea.getResultado());
    }

    @Test
    void seFallaAlAcabarseElTiempo() {
        Tarea tarea = new TareaFuego();
        tarea.actualizar(60);
        assertEquals(Tarea.Resultado.FALLADA, tarea.getResultado());
    }
}
