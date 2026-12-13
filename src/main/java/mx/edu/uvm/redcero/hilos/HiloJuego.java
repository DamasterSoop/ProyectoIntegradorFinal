package mx.edu.uvm.redcero.hilos;

import mx.edu.uvm.redcero.logica.LogicaJuego;
/** Hilo principal de la partida: actualiza el logica unas 60 veces por segundo. */
public class HiloJuego implements Runnable {

    private static final long PAUSA_MS = 16;
    private static final double PASO_MAXIMO = 0.05;

    private final LogicaJuego logica;
    private final Runnable dibujar;
    private final Runnable alTerminar;

    public HiloJuego(LogicaJuego logica, Runnable dibujar, Runnable alTerminar) {
        this.logica = logica;
        this.dibujar = dibujar;
        this.alTerminar = alTerminar;
    }

    @Override
    public void run() {
        long anterior = System.nanoTime();
        while (!Thread.currentThread().isInterrupted()) {
            long ahora = System.nanoTime();
            logica.actualizar(Math.min(PASO_MAXIMO, (ahora - anterior) / 1e9));
            anterior = ahora;
            dibujar.run();
            if (logica.getEstado().estaTerminado()) {
                alTerminar.run();
                return;
            }
            try {
                Thread.sleep(PAUSA_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
