package mx.edu.uvm.redcero.personajes;

import mx.edu.uvm.redcero.edificio.Mapa;

/** La jugadora. Se mueve con el teclado y no atraviesa paredes. */
public class Bombera extends Entidad {

    private static final double VELOCIDAD = 80;
    private static final double INVULNERABLE = 2;

    private boolean mirandoIzquierda;
    private boolean caminando;
    private double pasos;
    private double proteccion;

    public Bombera(double x, double y) {
        super(x, y);
    }

    /**
     * Mueve a la bombera.
     *
     * @param dx       dirección horizontal: -1, 0 o 1
     * @param dy       dirección vertical: -1, 0 o 1
     * @param segundos tiempo transcurrido desde el último cuadro
     * @param mapa     mapa contra el que se revisan los choques
     */
    public void mover(int dx, int dy, double segundos, Mapa mapa) {
        caminando = dx != 0 || dy != 0;
        if (!caminando) {
            return;
        }
        if (dx != 0) {
            mirandoIzquierda = dx < 0;
        }
        pasos += segundos;
        double avance = VELOCIDAD * segundos;
        // Cada eje por separado para poder deslizarse junto a una pared.
        double anterior = x;
        x += dx * avance;
        if (mapa.chocaConSolido(caja())) {
            x = anterior;
        }
        anterior = y;
        y += dy * avance;
        if (mapa.chocaConSolido(caja())) {
            y = anterior;
        }
    }

    public void avanzarTiempo(double segundos) {
        proteccion = Math.max(0, proteccion - segundos);
    }

    public void protegerUnMomento() {
        proteccion = INVULNERABLE;
    }

    public boolean estaProtegida() {
        return proteccion > 0;
    }

    public boolean miraIzquierda() {
        return mirandoIzquierda;
    }

    /** Cuadro de la animación de caminar: 0 o 1. */
    public int cuadro() {
        return caminando ? (int) (pasos * 8) % 2 : 0;
    }
}
