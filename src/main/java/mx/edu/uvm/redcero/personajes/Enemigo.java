package mx.edu.uvm.redcero.personajes;

/**
 * Sombra de humo: flota a través de las paredes y persigue a la bombera unos segundos.
 */
public class Enemigo extends Entidad {

    private static final double VELOCIDAD = 34;
    private static final double AVISO = 1;
    private static final double VIDA_UTIL = 9;

    private double edad;

    public Enemigo(double x, double y) {
        super(x, y);
    }

    /** Avanza hacia el objetivo; durante el aviso inicial se queda quieto. */
    public void perseguir(Entidad objetivo, double segundos) {
        edad += segundos;
        if (estaApareciendo()) {
            return;
        }
        double distancia = Math.hypot(objetivo.x - x, objetivo.y - y);
        if (distancia > 1) {
            x += (objetivo.x - x) / distancia * VELOCIDAD * segundos;
            y += (objetivo.y - y) / distancia * VELOCIDAD * segundos;
        }
    }

    public boolean estaApareciendo() {
        return edad < AVISO;
    }

    public boolean haTerminado() {
        return edad >= AVISO + VIDA_UTIL;
    }

    public int cuadro() {
        return (int) (edad * 4) % 2;
    }
}
