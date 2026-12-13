package mx.edu.uvm.redcero.hilos;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import mx.edu.uvm.redcero.logica.LogicaJuego;

class HilosTest {

    @Test
    void losHilosSeDetienenAlInterrumpirlos() throws InterruptedException {
        LogicaJuego logica = new LogicaJuego();
        Thread eventos = new Thread(new HiloEventos(logica));
        Thread juego = new Thread(new HiloJuego(logica, () -> { }, () -> { }));
        eventos.start();
        juego.start();
        eventos.interrupt();
        juego.interrupt();
        eventos.join(2000);
        juego.join(2000);
        assertFalse(eventos.isAlive());
        assertFalse(juego.isAlive());
    }
}
