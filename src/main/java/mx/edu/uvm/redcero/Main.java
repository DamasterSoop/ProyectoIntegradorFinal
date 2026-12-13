package mx.edu.uvm.redcero;

import javax.swing.SwingUtilities;

import mx.edu.uvm.redcero.interfaz.Ventana;

/** Punto de entrada de Atmósfera Crítica: Red Cero. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ventana().mostrar());
    }
}
