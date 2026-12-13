package mx.edu.uvm.redcero.logica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Rectangle;
import java.util.Random;

import org.junit.jupiter.api.Test;

import mx.edu.uvm.redcero.edificio.Mapa;

class GestorObjetosTest {

    @Test
    void recogeSoloLoQueTocaLaCaja() {
        GestorObjetos gestor = new GestorObjetos();
        gestor.generar(new Mapa(), new Random(1));
        assertTrue(gestor.recoger(new Rectangle(0, 0, 1, 1)).isEmpty());
        assertEquals(1, gestor.recoger(gestor.getObjetos().get(0).caja()).size());
        assertTrue(gestor.getObjetos().isEmpty());
    }
}
