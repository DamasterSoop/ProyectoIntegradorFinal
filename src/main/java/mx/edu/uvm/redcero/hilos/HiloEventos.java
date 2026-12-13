package mx.edu.uvm.redcero.hilos;

import mx.edu.uvm.redcero.logica.LogicaJuego;

/** Hilo que hace aparecer enemigos y objetos. Cada vez lo hace más seguido. */
public class HiloEventos implements Runnable {

    private static final long PAUSA_INICIAL = 5000;
    private static final long PAUSA_MINIMA = 2000;
    private static final long REDUCCION = 200;

    private final LogicaJuego logica;

    public HiloEventos(LogicaJuego logica) {
        this.logica = logica;
    }

    @Override
    public void run() {
        long pausa = PAUSA_INICIAL;
        logica.generarObjeto();
        logica.generarObjeto();
        while (!Thread.currentThread().isInterrupted() && !logica.getEstado().estaTerminado()) {
            try {
                Thread.sleep(pausa);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            logica.generarEnemigo();
            logica.generarObjeto();
            pausa = Math.max(PAUSA_MINIMA, pausa - REDUCCION);
        }
    }
}
