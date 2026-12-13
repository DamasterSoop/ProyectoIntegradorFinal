package mx.edu.uvm.redcero.interfaz;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import mx.edu.uvm.redcero.edificio.Mapa;
import mx.edu.uvm.redcero.logica.LogicaJuego;
import mx.edu.uvm.redcero.objetos.Recolectable;
import mx.edu.uvm.redcero.personajes.Bombera;
import mx.edu.uvm.redcero.personajes.Enemigo;
import mx.edu.uvm.redcero.sprites.SpritesPersonajes;
import mx.edu.uvm.redcero.sprites.SpritesEscenario;
import mx.edu.uvm.redcero.sprites.SpritesObjetos;
import mx.edu.uvm.redcero.tareas.Estacion;

/** Dibuja el mapa y las cosas que hay sobre él. */
final class DibujoMundo {

    private static final Color PISO = new Color(58, 68, 102);
    private static final Color PISO_ALTERNO = new Color(52, 61, 94);
    private static final Color PARED = new Color(139, 155, 180);
    private static final Color SOMBRA_PARED = new Color(90, 105, 136);

    private DibujoMundo() {
    }

    static void dibujar(Graphics2D g, LogicaJuego logica) {
        int cuadro = (int) (logica.getReloj() * 6) % 2;
        dibujarMapa(g, logica.getMapa(), cuadro);
        for (Estacion estacion : logica.getEstaciones()) {
            dibujarEstacion(g, estacion, cuadro);
        }
        for (Recolectable objeto : logica.getObjetos()) {
            BufferedImage imagen = switch (objeto.tipo()) {
                case EXTINTOR -> SpritesObjetos.EXTINTOR;
                case TANQUE -> SpritesObjetos.TANQUE;
                case CABLE -> SpritesObjetos.CABLE;
            };
            g.drawImage(imagen, objeto.columna() * Mapa.CELDA, objeto.fila() * Mapa.CELDA - cuadro, null);
        }
        dibujarBombera(g, logica.getBombera(), cuadro);
        for (Enemigo enemigo : logica.getEnemigos()) {
            // Mientras aparece parpadea y todavía no hace daño.
            if (!enemigo.estaApareciendo() || cuadro == 0) {
                BufferedImage imagen = enemigo.cuadro() == 0 ? SpritesPersonajes.SOMBRA_1 : SpritesPersonajes.SOMBRA_2;
                g.drawImage(imagen, enemigo.getX(), enemigo.getY(), null);
            }
        }
    }

    private static void dibujarMapa(Graphics2D g, Mapa mapa, int cuadro) {
        for (int fila = 0; fila < mapa.filas(); fila++) {
            for (int col = 0; col < mapa.columnas(); col++) {
                int x = col * Mapa.CELDA;
                int y = fila * Mapa.CELDA;
                dibujarCelda(g, mapa.simboloEn(col, fila), x, y, (col + fila) % 2 == 0, cuadro);
            }
        }
    }

    private static void dibujarCelda(Graphics2D g, char simbolo, int x, int y, boolean clara, int cuadro) {
        int lado = Mapa.CELDA;
        if (simbolo == '#') {
            g.setColor(PARED);
            g.fillRect(x, y, lado, lado);
            g.setColor(SOMBRA_PARED);
            g.fillRect(x, y + lado - 4, lado, 4);
            return;
        }
        g.setColor(clara ? PISO : PISO_ALTERNO);
        g.fillRect(x, y, lado, lado);
        if (simbolo == 'R') {
            g.drawImage(SpritesEscenario.ESCOMBRO, x, y, null);
        } else if (simbolo == 'F') {
            g.drawImage(cuadro == 0 ? SpritesEscenario.FUEGO_1 : SpritesEscenario.FUEGO_2, x, y, null);
        }
    }

    private static void dibujarEstacion(Graphics2D g, Estacion estacion, int cuadro) {
        int x = estacion.getColumna() * Mapa.CELDA;
        int y = estacion.getFila() * Mapa.CELDA;
        BufferedImage imagen = switch (estacion.getTipo()) {
            case 'C' -> SpritesEscenario.PANEL;
            case 'I' -> SpritesEscenario.FOGATA;
            default -> SpritesEscenario.TUBERIA;
        };
        g.drawImage(imagen, x, y, null);
        if (estacion.estaActiva()) {
            g.setColor(Pantalla.AMARILLO);
            g.drawOval(x - 3 - cuadro, y - 3 - cuadro, Mapa.CELDA + 5 + 2 * cuadro, Mapa.CELDA + 5 + 2 * cuadro);
        }
    }

    private static void dibujarBombera(Graphics2D g, Bombera bombera, int cuadro) {
        // Parpadea mientras está protegida tras un golpe.
        if (bombera.estaProtegida() && cuadro == 0) {
            return;
        }
        BufferedImage imagen = bombera.cuadro() == 0 ? SpritesPersonajes.BOMBERA_1 : SpritesPersonajes.BOMBERA_2;
        if (bombera.miraIzquierda()) {
            g.drawImage(imagen, bombera.getX() + Mapa.CELDA, bombera.getY(), -Mapa.CELDA, Mapa.CELDA, null);
        } else {
            g.drawImage(imagen, bombera.getX(), bombera.getY(), null);
        }
    }
}
