package mx.edu.uvm.redcero.interfaz;

import java.awt.Color;
import java.awt.Graphics2D;

import mx.edu.uvm.redcero.logica.LogicaJuego;

/** Dibuja la barra inferior con puntos, vidas y ayuda. */
final class DibujoBarra {

    private static final int Y = 267;

    private DibujoBarra() {
    }

    static void dibujar(Graphics2D g, LogicaJuego logica) {
        g.setFont(Pantalla.LETRA);
        g.setColor(Pantalla.AMARILLO);
        g.drawString("PUNTOS " + logica.getEstado().getPuntos(), 8, Y);
        g.setColor(Pantalla.ROJO);
        g.drawString("VIDAS " + "♥".repeat(logica.getEstado().getVidas()), 400, Y);
        if (logica.getTareaActual() == null && logica.estacionCercana() != null) {
            g.setColor(Color.WHITE);
            Pantalla.centrar(g, "Pulsa E", Y);
        }
    }
}
