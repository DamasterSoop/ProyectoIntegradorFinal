package mx.edu.uvm.redcero.tareas;

import java.awt.event.KeyEvent;

/** Apagar fuego: pulsar ESPACIO varias veces para llenar la barra. */
public class TareaFuego extends Tarea {

    private static final double POR_PULSO = 0.08;
    private static final double PERDIDA_POR_SEGUNDO = 0.12;

    private double llenado;

    public TareaFuego() {
        super(5);
    }

    @Override
    protected void avanzar(double segundos) {
        llenado = Math.max(0, llenado - PERDIDA_POR_SEGUNDO * segundos);
    }

    @Override
    protected void procesarTecla(int codigo) {
        if (codigo == KeyEvent.VK_SPACE) {
            llenado = Math.min(1, llenado + POR_PULSO);
            if (llenado >= 1) {
                completar();
            }
        }
    }

    @Override
    public String instrucciones() {
        return "FUEGO: pulsa ESPACIO rápido";
    }

    public double getLlenado() {
        return llenado;
    }
}
