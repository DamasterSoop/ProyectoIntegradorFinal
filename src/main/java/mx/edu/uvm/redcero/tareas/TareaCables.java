package mx.edu.uvm.redcero.tareas;

import java.util.Random;

/** Conectar cables: pulsar las teclas que aparecen, en orden. */
public class TareaCables extends Tarea {

    private static final String LETRAS = "QRTFGHJK";
    private static final int CANTIDAD = 5;

    private final String secuencia;
    private int avance;

    public TareaCables(Random azar) {
        super(7);
        StringBuilder texto = new StringBuilder();
        for (int i = 0; i < CANTIDAD; i++) {
            texto.append(LETRAS.charAt(azar.nextInt(LETRAS.length())));
        }
        secuencia = texto.toString();
    }

    @Override
    protected void procesarTecla(int codigo) {
        // Los códigos de las letras coinciden con su carácter en mayúscula.
        if (codigo != secuencia.charAt(avance)) {
            fallar();
            return;
        }
        avance++;
        if (avance == secuencia.length()) {
            completar();
        }
    }

    @Override
    public String instrucciones() {
        return "CABLES: teclea en orden";
    }

    public String getSecuencia() {
        return secuencia;
    }

    public int getAvance() {
        return avance;
    }
}
