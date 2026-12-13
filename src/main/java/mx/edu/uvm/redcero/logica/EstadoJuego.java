package mx.edu.uvm.redcero.logica;

/** Puntos y vidas. Lo comparten varios hilos, por eso sus métodos son synchronized. */
public class EstadoJuego {

    public static final int VIDAS_INICIALES = 3;

    private int puntos;
    private int vidas = VIDAS_INICIALES;

    public synchronized void sumarPuntos(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("Los puntos no pueden ser negativos: " + cantidad);
        }
        puntos += cantidad;
    }

    public synchronized void quitarVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

    public synchronized int getPuntos() {
        return puntos;
    }

    public synchronized int getVidas() {
        return vidas;
    }

    public synchronized boolean estaTerminado() {
        return vidas == 0;
    }
}
