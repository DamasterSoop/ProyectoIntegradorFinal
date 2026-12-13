package mx.edu.uvm.redcero.logica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import mx.edu.uvm.redcero.personajes.Enemigo;

class LogicaJuegoTest {

    @Test
    void laBomberaSeMueveConElTeclado() {
        LogicaJuego logica = new LogicaJuego();
        int inicial = logica.getBombera().getX();
        logica.presionar(KeyEvent.VK_D);
        logica.actualizar(0.5);
        assertTrue(logica.getBombera().getX() > inicial);
    }

    @Test
    void noAtraviesaLasParedes() {
        LogicaJuego logica = new LogicaJuego();
        logica.presionar(KeyEvent.VK_A);
        for (int i = 0; i < 400; i++) {
            logica.actualizar(0.05);
        }
        assertFalse(logica.getMapa().chocaConSolido(logica.getBombera().caja()));
    }

    @Test
    void generaEnemigosYObjetosConLimite() {
        LogicaJuego logica = new LogicaJuego();
        for (int i = 0; i < 100; i++) {
            logica.generarEnemigo();
            logica.generarObjeto();
        }
        assertEquals(4, logica.getEnemigos().size());
        assertEquals(5, logica.getObjetos().size());
    }

    @Test
    void sePierdeUnaVidaSiUnEnemigoLaAlcanza() {
        LogicaJuego logica = new LogicaJuego();
        logica.generarEnemigo();
        while (logica.getEnemigos().isEmpty()) {
            logica.generarEnemigo();
        }
        for (int i = 0; i < 200; i++) {
            logica.actualizar(0.05);
        }
        assertTrue(logica.getEstado().getVidas() < EstadoJuego.VIDAS_INICIALES);
    }

    @Test
    void conLaTeclaESeAbreLaTareaYAlCompletarlaSumaPuntos() {
        LogicaJuego logica = new LogicaJuego();
        // La estación de fuego está justo arriba del inicio.
        logica.presionar(KeyEvent.VK_W);
        for (int i = 0; i < 100 && logica.estacionCercana() == null; i++) {
            logica.actualizar(0.05);
        }
        logica.presionar(KeyEvent.VK_E);
        assertNotNull(logica.getTareaActual());
        for (int i = 0; i < 20; i++) {
            logica.presionar(KeyEvent.VK_SPACE);
        }
        assertNull(logica.getTareaActual());
        assertTrue(logica.getEstado().getPuntos() >= 100);
    }

    @Test
    void avisaCadaGolpeMenosElUltimo() {
        List<Suceso> sucesos = new ArrayList<>();
        LogicaJuego logica = new LogicaJuego(sucesos::add);
        for (int i = 0; i < 2000 && !logica.getEstado().estaTerminado(); i++) {
            logica.generarEnemigo();
            logica.actualizar(0.05);
        }
        assertTrue(logica.getEstado().estaTerminado());
        assertEquals(EstadoJuego.VIDAS_INICIALES - 1,
                sucesos.stream().filter(Suceso.GOLPE::equals).count());
    }

    @Test
    void escCierraElMinijuegoSinPerderVida() {
        LogicaJuego logica = logicaConTareaAbierta();
        logica.presionar(KeyEvent.VK_ESCAPE);
        assertNull(logica.getTareaActual());
        assertEquals(EstadoJuego.VIDAS_INICIALES, logica.getEstado().getVidas());
    }

    @Test
    void dejarQueSeAcabeElTiempoQuitaUnaVida() {
        LogicaJuego logica = logicaConTareaAbierta();
        for (int i = 0; i < 200; i++) {
            logica.actualizar(0.05);
        }
        assertNull(logica.getTareaActual());
        assertEquals(EstadoJuego.VIDAS_INICIALES - 1, logica.getEstado().getVidas());
    }

    @Test
    void alSoltarLasTeclasLaBomberaSeDetiene() {
        LogicaJuego logica = new LogicaJuego();
        int inicial = logica.getBombera().getX();
        logica.presionar(KeyEvent.VK_D);
        logica.soltar(KeyEvent.VK_D);
        logica.presionar(KeyEvent.VK_A);
        logica.soltarTodo();
        logica.actualizar(0.5);
        assertEquals(inicial, logica.getBombera().getX());
    }

    @Test
    void losEnemigosSeDetienenDuranteElMinijuego() {
        LogicaJuego logica = new LogicaJuego();
        while (logica.getEnemigos().isEmpty()) {
            logica.generarEnemigo();
        }
        abrirTarea(logica);
        Enemigo enemigo = logica.getEnemigos().get(0);
        int x = enemigo.getX();
        int y = enemigo.getY();
        for (int i = 0; i < 40; i++) {
            logica.actualizar(0.05);
        }
        logica.generarEnemigo();
        assertEquals(x, enemigo.getX());
        assertEquals(y, enemigo.getY());
        assertEquals(1, logica.getEnemigos().size());
    }

    private static LogicaJuego logicaConTareaAbierta() {
        LogicaJuego logica = new LogicaJuego();
        abrirTarea(logica);
        return logica;
    }

    private static void abrirTarea(LogicaJuego logica) {
        logica.presionar(KeyEvent.VK_W);
        for (int i = 0; i < 100 && logica.estacionCercana() == null; i++) {
            logica.actualizar(0.05);
        }
        logica.presionar(KeyEvent.VK_E);
        assertNotNull(logica.getTareaActual());
    }
}
