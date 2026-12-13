package mx.edu.uvm.redcero.sprites;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Map;

/** Convierte una cuadrícula de letras en una imagen: cada letra es un color. */
public final class Sprite {

    private static final Map<Character, Color> PALETA = Map.ofEntries(
            Map.entry('k', new Color(24, 20, 37)),
            Map.entry('r', new Color(228, 59, 68)),
            Map.entry('R', new Color(158, 40, 53)),
            Map.entry('y', new Color(254, 231, 97)),
            Map.entry('o', new Color(247, 118, 34)),
            Map.entry('s', new Color(232, 183, 150)),
            Map.entry('b', new Color(18, 78, 137)),
            Map.entry('c', new Color(44, 232, 245)),
            Map.entry('g', new Color(139, 155, 180)),
            Map.entry('G', new Color(90, 105, 136)),
            Map.entry('D', new Color(58, 68, 102)),
            Map.entry('w', new Color(255, 255, 255)),
            Map.entry('m', new Color(115, 62, 57)),
            Map.entry('v', new Color(99, 199, 77)));

    private Sprite() {
    }

    /** El punto y cualquier letra fuera de la paleta quedan transparentes. */
    public static BufferedImage crear(String... renglones) {
        BufferedImage imagen = new BufferedImage(renglones[0].length(), renglones.length,
                BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < renglones.length; y++) {
            for (int x = 0; x < renglones[y].length(); x++) {
                Color color = PALETA.get(renglones[y].charAt(x));
                if (color != null) {
                    imagen.setRGB(x, y, color.getRGB());
                }
            }
        }
        return imagen;
    }
}
