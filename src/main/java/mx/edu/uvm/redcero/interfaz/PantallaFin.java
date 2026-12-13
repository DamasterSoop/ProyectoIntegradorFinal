package mx.edu.uvm.redcero.interfaz;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import mx.edu.uvm.redcero.puntajes.PuntajesException;
import mx.edu.uvm.redcero.puntajes.TableroPuntajes;

/** Fin de la partida: se escribe el nombre y se guarda el puntaje. */
public class PantallaFin extends Pantalla {

    private static final long serialVersionUID = 1L;
    private static final int LARGO_NOMBRE = 12;

    private final transient Ventana ventana;
    private final transient TableroPuntajes tablero;
    private final StringBuilder nombre = new StringBuilder();
    private int puntos;
    private String error;

    public PantallaFin(Ventana ventana, TableroPuntajes tablero) {
        this.ventana = ventana;
        this.tablero = tablero;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                escribir(e.getKeyChar());
            }

            @Override
            public void keyPressed(KeyEvent e) {
                controlar(e.getKeyCode());
            }
        });
    }

    public void preparar(int puntosFinales) {
        puntos = puntosFinales;
        nombre.setLength(0);
        error = null;
    }

    private void escribir(char letra) {
        if (Character.isLetterOrDigit(letra) && nombre.length() < LARGO_NOMBRE) {
            nombre.append(Character.toUpperCase(letra));
            repaint();
        }
    }

    private void controlar(int codigo) {
        if (codigo == KeyEvent.VK_BACK_SPACE && !nombre.isEmpty()) {
            nombre.deleteCharAt(nombre.length() - 1);
        } else if (codigo == KeyEvent.VK_ENTER) {
            guardar();
        } else if (codigo == KeyEvent.VK_ESCAPE) {
            ventana.verMenu();
        }
        repaint();
    }

    private void guardar() {
        try {
            tablero.registrar(nombre.toString(), puntos);
            ventana.verTablero();
        } catch (PuntajesException e) {
            error = e.getMessage() + " (ESC para salir)";
        }
    }

    @Override
    protected void dibujar(Graphics2D g) {
        g.setFont(TITULO);
        g.setColor(ROJO);
        centrar(g, "FIN DEL JUEGO", 70);
        g.setFont(LETRA);
        g.setColor(AMARILLO);
        centrar(g, "Puntaje: " + puntos, 110);
        g.setColor(Color.WHITE);
        centrar(g, "Escribe tu nombre y pulsa ENTER", 150);
        centrar(g, nombre + "_", 175);
        if (error != null) {
            g.setColor(ROJO);
            centrar(g, error, 215);
        }
    }
}
