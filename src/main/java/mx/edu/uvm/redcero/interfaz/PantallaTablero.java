package mx.edu.uvm.redcero.interfaz;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

import mx.edu.uvm.redcero.puntajes.Puntaje;
import mx.edu.uvm.redcero.puntajes.PuntajesException;
import mx.edu.uvm.redcero.puntajes.TableroPuntajes;

/** Muestra los mejores puntajes guardados. */
public class PantallaTablero extends Pantalla {

    private static final long serialVersionUID = 1L;

    private final transient TableroPuntajes tablero;
    private transient List<Puntaje> puntajes = List.of();
    private String error;

    public PantallaTablero(Ventana ventana, TableroPuntajes tablero) {
        this.tablero = tablero;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE || e.getKeyCode() == KeyEvent.VK_ENTER) {
                    ventana.verMenu();
                }
            }
        });
    }

    @Override
    public void alMostrar() {
        super.alMostrar();
        try {
            puntajes = tablero.leer();
            error = null;
        } catch (PuntajesException e) {
            puntajes = List.of();
            error = e.getMessage();
        }
        repaint();
    }

    @Override
    protected void dibujar(Graphics2D g) {
        g.setFont(TITULO);
        g.setColor(AMARILLO);
        centrar(g, "TABLERO", 45);
        g.setFont(LETRA);
        g.setColor(Color.WHITE);
        if (error != null) {
            g.setColor(ROJO);
            centrar(g, error, 120);
        } else if (puntajes.isEmpty()) {
            centrar(g, "Todavía no hay puntajes", 120);
        } else {
            for (int i = 0; i < puntajes.size(); i++) {
                Puntaje p = puntajes.get(i);
                centrar(g, String.format("%2d. %-12s %6d", i + 1, p.nombre(), p.puntos()), 75 + i * 16);
            }
        }
        g.setColor(Color.LIGHT_GRAY);
        centrar(g, "ESC: volver", 255);
    }
}
