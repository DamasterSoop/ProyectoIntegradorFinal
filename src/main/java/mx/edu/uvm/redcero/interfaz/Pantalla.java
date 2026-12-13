package mx.edu.uvm.redcero.interfaz;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

/**
 * Base de las pantallas. Se dibuja en un lienzo de 480x270 que se amplía sin
 * suavizado, para lograr el estilo de 16 bits a cualquier resolución.
 */
public abstract class Pantalla extends JPanel {

    public static final int ANCHO = 480;
    public static final int ALTO = 270;

    protected static final Color FONDO = new Color(24, 20, 37);
    protected static final Color AMARILLO = new Color(254, 231, 97);
    protected static final Color ROJO = new Color(228, 59, 68);
    protected static final Color VERDE = new Color(99, 199, 77);
    protected static final Font LETRA = new Font(Font.MONOSPACED, Font.BOLD, 11);
    protected static final Font TITULO = new Font(Font.MONOSPACED, Font.BOLD, 28);

    private static final long serialVersionUID = 1L;

    private final transient BufferedImage lienzo =
            new BufferedImage(ANCHO, ALTO, BufferedImage.TYPE_INT_RGB);

    protected Pantalla() {
        setBackground(Color.BLACK);
        setFocusable(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D pixeles = lienzo.createGraphics();
        pixeles.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        pixeles.setColor(FONDO);
        pixeles.fillRect(0, 0, ANCHO, ALTO);
        dibujar(pixeles);
        pixeles.dispose();

        double escala = Math.min(getWidth() / (double) ANCHO, getHeight() / (double) ALTO);
        int ancho = (int) (ANCHO * escala);
        int alto = (int) (ALTO * escala);
        Graphics2D destino = (Graphics2D) g;
        destino.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        destino.drawImage(lienzo, (getWidth() - ancho) / 2, (getHeight() - alto) / 2, ancho, alto, null);
    }

    protected static void centrar(Graphics2D g, String texto, int y) {
        int x = (ANCHO - g.getFontMetrics().stringWidth(texto)) / 2;
        g.drawString(texto, x, y);
    }

    /** Se llama cada vez que la pantalla se muestra. */
    public void alMostrar() {
        requestFocusInWindow();
    }

    protected abstract void dibujar(Graphics2D g);
}
