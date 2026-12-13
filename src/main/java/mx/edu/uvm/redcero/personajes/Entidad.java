package mx.edu.uvm.redcero.personajes;

import java.awt.Rectangle;

/** Base de los personajes que se mueven por el mapa. La posición está en píxeles. */
public abstract class Entidad {

    public static final int TAMANO = 16;

    protected double x;
    protected double y;

    protected Entidad(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return (int) Math.round(x);
    }

    public int getY() {
        return (int) Math.round(y);
    }

    /** Caja de colisión, un poco más chica que el sprite. */
    public Rectangle caja() {
        return new Rectangle(getX() + 3, getY() + 3, TAMANO - 6, TAMANO - 4);
    }
}
