package mx.edu.uvm.redcero.hilos;

import mx.edu.uvm.redcero.logica.LogicaJuego;

/** Junta una partida con sus dos hilos para iniciarlos y detenerlos a la vez. */
public class Partida {

    private final Thread hiloJuego;
    private final Thread hiloEventos;

    public Partida(LogicaJuego logica, Runnable dibujar, Runnable alTerminar) {
        hiloJuego = new Thread(new HiloJuego(logica, dibujar, alTerminar), "juego");
        hiloEventos = new Thread(new HiloEventos(logica), "eventos");
    }

    public void iniciar() {
        hiloJuego.start();
        hiloEventos.start();
    }

    public void detener() {
        hiloJuego.interrupt();
        hiloEventos.interrupt();
    }
}
