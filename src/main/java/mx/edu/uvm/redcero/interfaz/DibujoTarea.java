package mx.edu.uvm.redcero.interfaz;

import java.awt.Color;
import java.awt.Graphics2D;

import mx.edu.uvm.redcero.tareas.Tarea;
import mx.edu.uvm.redcero.tareas.TareaCables;
import mx.edu.uvm.redcero.tareas.TareaFuego;
import mx.edu.uvm.redcero.tareas.TareaFuga;

/** Dibuja la ventanita del minijuego encima del mapa. */
final class DibujoTarea {

    private static final int X = 120;
    private static final int Y = 80;
    private static final int ANCHO = 240;
    private static final int ALTO = 100;
    private static final int BARRA_X = X + 20;
    private static final int BARRA_Y = Y + 45;
    private static final int BARRA = ANCHO - 40;

    private DibujoTarea() {
    }

    static void dibujar(Graphics2D g, Tarea tarea) {
        g.setColor(Pantalla.FONDO);
        g.fillRect(X, Y, ANCHO, ALTO);
        g.setColor(Pantalla.AMARILLO);
        g.drawRect(X, Y, ANCHO, ALTO);
        g.setFont(Pantalla.LETRA);
        Pantalla.centrar(g, tarea.instrucciones(), Y + 20);

        if (tarea instanceof TareaCables cables) {
            dibujarCables(g, cables);
        } else if (tarea instanceof TareaFuego fuego) {
            g.setColor(Color.DARK_GRAY);
            g.fillRect(BARRA_X, BARRA_Y, BARRA, 16);
            g.setColor(Pantalla.ROJO);
            g.fillRect(BARRA_X, BARRA_Y, (int) (BARRA * fuego.getLlenado()), 16);
        } else if (tarea instanceof TareaFuga fuga) {
            dibujarFuga(g, fuga);
        }
        g.setColor(Color.LIGHT_GRAY);
        Pantalla.centrar(g, String.format("Tiempo: %.1f   ESC: salir", tarea.getTiempoRestante()), Y + 88);
    }

    private static void dibujarCables(Graphics2D g, TareaCables cables) {
        String secuencia = cables.getSecuencia();
        for (int i = 0; i < secuencia.length(); i++) {
            int x = BARRA_X + 12 + i * 36;
            g.setColor(i < cables.getAvance() ? Pantalla.VERDE : Color.WHITE);
            g.drawRect(x, BARRA_Y, 20, 20);
            g.drawString(String.valueOf(secuencia.charAt(i)), x + 7, BARRA_Y + 14);
        }
    }

    private static void dibujarFuga(Graphics2D g, TareaFuga fuga) {
        g.setColor(Color.DARK_GRAY);
        g.fillRect(BARRA_X, BARRA_Y, BARRA, 16);
        g.setColor(Pantalla.VERDE);
        g.fillRect(BARRA_X + (int) (BARRA * TareaFuga.INICIO_ZONA), BARRA_Y,
                (int) (BARRA * (TareaFuga.FIN_ZONA - TareaFuga.INICIO_ZONA)), 16);
        g.setColor(Color.WHITE);
        g.fillRect(BARRA_X + (int) (BARRA * fuga.getPosicion()) - 1, BARRA_Y - 4, 3, 24);
    }
}
