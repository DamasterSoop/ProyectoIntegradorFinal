package mx.edu.uvm.redcero.tareas;

import java.awt.event.KeyEvent;

/** Sellar la fuga: detener la aguja dentro de la zona verde. */
public class TareaFuga extends Tarea {

    public static final double INICIO_ZONA = 0.40;
    public static final double FIN_ZONA = 0.62;
    private static final double VELOCIDAD = 0.9;

    private double posicion;
    private double sentido = 1;

    public TareaFuga() {
        super(6);
    }

    @Override
    protected void avanzar(double segundos) {
        posicion += sentido * VELOCIDAD * segundos;
        if (posicion >= 1) {
            posicion = 1;
            sentido = -1;
        } else if (posicion <= 0) {
            posicion = 0;
            sentido = 1;
        }
    }

    @Override
    protected void procesarTecla(int codigo) {
        if (codigo != KeyEvent.VK_SPACE) {
            return;
        }
        if (posicion >= INICIO_ZONA && posicion <= FIN_ZONA) {
            completar();
        } else {
            fallar();
        }
    }

    @Override
    public String instrucciones() {
        return "FUGA: ESPACIO en la zona verde";
    }

    public double getPosicion() {
        return posicion;
    }
}
