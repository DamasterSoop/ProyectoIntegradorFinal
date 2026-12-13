package mx.edu.uvm.redcero.interfaz;

import java.awt.Graphics2D;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Timer;

import mx.edu.uvm.redcero.sprites.SpritesPersonajes;
import mx.edu.uvm.redcero.sprites.SpritesEscenario;

/** Pantalla de inicio: Jugar, Tablero y Salir. */
public class PantallaMenu extends Pantalla {

    private static final long serialVersionUID = 1L;
    private static final String[] OPCIONES = {"JUGAR", "TABLERO", "SALIR"};

    private final transient Ventana ventana;
    private final Timer animacion;
    private int seleccion;
    private int cuadro;

    public PantallaMenu(Ventana ventana) {
        this.ventana = ventana;
        animacion = new Timer(200, e -> {
            cuadro = 1 - cuadro;
            repaint();
        });
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                navegar(e.getKeyCode());
            }
        });
    }

    private void navegar(int codigo) {
        if (codigo == KeyEvent.VK_UP || codigo == KeyEvent.VK_W) {
            seleccion = (seleccion + OPCIONES.length - 1) % OPCIONES.length;
        } else if (codigo == KeyEvent.VK_DOWN || codigo == KeyEvent.VK_S) {
            seleccion = (seleccion + 1) % OPCIONES.length;
        } else if (codigo == KeyEvent.VK_ENTER || codigo == KeyEvent.VK_SPACE) {
            elegir();
        }
        repaint();
    }

    private void elegir() {
        animacion.stop();
        switch (seleccion) {
            case 0 -> ventana.jugar();
            case 1 -> ventana.verTablero();
            default -> ventana.salir();
        }
    }

    @Override
    public void alMostrar() {
        super.alMostrar();
        animacion.start();
    }

    @Override
    protected void dibujar(Graphics2D g) {
        g.setFont(TITULO);
        g.setColor(ROJO);
        centrar(g, "ATMÓSFERA CRÍTICA", 55);
        g.setColor(AMARILLO);
        centrar(g, "RED CERO", 85);
        g.setFont(LETRA);
        for (int i = 0; i < OPCIONES.length; i++) {
            g.setColor(i == seleccion ? AMARILLO : java.awt.Color.GRAY);
            centrar(g, (i == seleccion ? "> " : "  ") + OPCIONES[i] + "  ", 135 + i * 20);
        }
        g.setColor(java.awt.Color.LIGHT_GRAY);
        centrar(g, "WASD/flechas: mover   E: tarea   ESC: volver", 250);
        g.drawImage(cuadro == 0 ? SpritesPersonajes.BOMBERA_1 : SpritesPersonajes.BOMBERA_2, 70, 140, 48, 48, null);
        g.drawImage(cuadro == 0 ? SpritesEscenario.FUEGO_1 : SpritesEscenario.FUEGO_2, 362, 140, 48, 48, null);
    }
}
