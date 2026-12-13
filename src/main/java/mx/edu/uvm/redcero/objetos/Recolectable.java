package mx.edu.uvm.redcero.objetos;

import java.awt.Rectangle;

import mx.edu.uvm.redcero.edificio.Mapa;

/** Un objeto colocado en una celda del mapa. */
public record Recolectable(TipoObjeto tipo, int columna, int fila) {

    public Rectangle caja() {
        return new Rectangle(columna * Mapa.CELDA, fila * Mapa.CELDA, Mapa.CELDA, Mapa.CELDA);
    }
}
