package mx.edu.uvm.redcero.edificio;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** El edificio, dibujado como una cuadrícula de celdas de 16x16 píxeles. */
public class Mapa {

    public static final int CELDA = 16;

    // # pared   . piso   R escombro   F fuego fijo
    // C tarea de cables   I tarea de fuego   G tarea de fuga   B inicio de la bombera
    @SuppressWarnings("java:S1192") // Los renglones repetidos son parte del dibujo.
    private static final String[] PLANO = {
        "##############################",
        "#........#..........#........#",
        "#.C......#.....I....#......G.#",
        "#........#..........#........#",
        "#...R....................R...#",
        "#........#..........#........#",
        "####..########..########..####",
        "#............................#",
        "#......F.......B......F......#",
        "#............................#",
        "####..########..########..####",
        "#........#..........#........#",
        "#...R....................R...#",
        "#........#.......F..#........#",
        "#.I......#....G.....#......C.#",
        "##############################",
    };

    public int columnas() {
        return PLANO[0].length();
    }

    public int filas() {
        return PLANO.length;
    }

    /** Devuelve el símbolo de la celda; fuera del mapa cuenta como pared. */
    public char simboloEn(int columna, int fila) {
        if (fila < 0 || fila >= filas() || columna < 0 || columna >= columnas()) {
            return '#';
        }
        return PLANO[fila].charAt(columna);
    }

    public boolean esSolida(int columna, int fila) {
        char simbolo = simboloEn(columna, fila);
        return simbolo == '#' || simbolo == 'R';
    }

    /** Indica si un rectángulo (en píxeles) toca una pared o un escombro. */
    public boolean chocaConSolido(Rectangle caja) {
        for (int fila = caja.y / CELDA; fila <= (caja.y + caja.height - 1) / CELDA; fila++) {
            for (int col = caja.x / CELDA; col <= (caja.x + caja.width - 1) / CELDA; col++) {
                if (esSolida(col, fila)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Celdas (x = columna, y = fila) que tienen el símbolo indicado. */
    public List<Point> buscar(char simbolo) {
        List<Point> celdas = new ArrayList<>();
        for (int fila = 0; fila < filas(); fila++) {
            for (int col = 0; col < columnas(); col++) {
                if (simboloEn(col, fila) == simbolo) {
                    celdas.add(new Point(col, fila));
                }
            }
        }
        return celdas;
    }

    /** Una celda de piso vacía elegida al azar. */
    public Point celdaLibre(Random azar) {
        List<Point> libres = buscar('.');
        return libres.get(azar.nextInt(libres.size()));
    }
}
