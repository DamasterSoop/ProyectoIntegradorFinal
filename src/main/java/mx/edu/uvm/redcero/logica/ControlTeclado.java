package mx.edu.uvm.redcero.logica;

import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;

/** Recuerda las teclas presionadas y las convierte en una dirección. */
class ControlTeclado {

    private final Set<Integer> teclas = new HashSet<>();

    void presionar(int codigo) {
        teclas.add(codigo);
    }

    void soltar(int codigo) {
        teclas.remove(codigo);
    }

    void soltarTodo() {
        teclas.clear();
    }

    /** Devuelve -1 (izquierda), 0 o 1 (derecha). */
    int horizontal() {
        return eje(KeyEvent.VK_A, KeyEvent.VK_LEFT, KeyEvent.VK_D, KeyEvent.VK_RIGHT);
    }

    /** Devuelve -1 (arriba), 0 o 1 (abajo). */
    int vertical() {
        return eje(KeyEvent.VK_W, KeyEvent.VK_UP, KeyEvent.VK_S, KeyEvent.VK_DOWN);
    }

    private int eje(int menos, int menosAlterno, int mas, int masAlterno) {
        int valor = 0;
        if (teclas.contains(menos) || teclas.contains(menosAlterno)) {
            valor--;
        }
        if (teclas.contains(mas) || teclas.contains(masAlterno)) {
            valor++;
        }
        return valor;
    }
}
