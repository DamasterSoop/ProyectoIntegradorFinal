package mx.edu.uvm.redcero.logica;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import mx.edu.uvm.redcero.edificio.Mapa;
import mx.edu.uvm.redcero.objetos.Recolectable;
import mx.edu.uvm.redcero.objetos.TipoObjeto;

/** Coloca los objetos recolectables y detecta cuándo se recogen. */
class GestorObjetos {

    private static final int MAXIMO = 5;

    private final List<Recolectable> objetos = new ArrayList<>();

    void generar(Mapa mapa, Random azar) {
        if (objetos.size() >= MAXIMO) {
            return;
        }
        Point celda = mapa.celdaLibre(azar);
        TipoObjeto[] tipos = TipoObjeto.values();
        objetos.add(new Recolectable(tipos[azar.nextInt(tipos.length)], celda.x, celda.y));
    }

    /** Retira los objetos que toca la caja y los devuelve. */
    List<Recolectable> recoger(Rectangle caja) {
        List<Recolectable> recogidos = new ArrayList<>();
        Iterator<Recolectable> recorrido = objetos.iterator();
        while (recorrido.hasNext()) {
            Recolectable objeto = recorrido.next();
            if (caja.intersects(objeto.caja())) {
                recogidos.add(objeto);
                recorrido.remove();
            }
        }
        return recogidos;
    }

    List<Recolectable> getObjetos() {
        return List.copyOf(objetos);
    }
}
