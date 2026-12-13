package mx.edu.uvm.redcero.tareas;

import java.util.Random;

/** Lugar del mapa donde se hace una tarea. Se reactiva unos segundos después. */
public class Estacion {

    private static final double RECARGA = 12;

    private final char tipo;
    private final int columna;
    private final int fila;
    private double espera;

    public Estacion(char tipo, int columna, int fila) {
        this.tipo = tipo;
        this.columna = columna;
        this.fila = fila;
    }

    public Tarea crearTarea(Random azar) {
        return switch (tipo) {
            case 'C' -> new TareaCables(azar);
            case 'I' -> new TareaFuego();
            case 'G' -> new TareaFuga();
            default -> throw new IllegalStateException("Tipo de estación desconocido: " + tipo);
        };
    }

    public void desactivar() {
        espera = RECARGA;
    }

    public void avanzarTiempo(double segundos) {
        espera = Math.max(0, espera - segundos);
    }

    public boolean estaActiva() {
        return espera <= 0;
    }

    public char getTipo() {
        return tipo;
    }

    public int getColumna() {
        return columna;
    }

    public int getFila() {
        return fila;
    }
}
