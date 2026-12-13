package mx.edu.uvm.redcero.logica;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import mx.edu.uvm.redcero.edificio.Mapa;
import mx.edu.uvm.redcero.personajes.Bombera;
import mx.edu.uvm.redcero.personajes.Enemigo;

/** Crea, mueve y retira a los enemigos. */
class GestorEnemigos {

    private static final int MAXIMO = 4;
    private static final int DISTANCIA_SEGURA = 90;

    private final List<Enemigo> enemigos = new ArrayList<>();

    /** Aparece un enemigo, siempre lejos de la bombera. */
    void generar(Mapa mapa, Random azar, Bombera bombera) {
        if (enemigos.size() >= MAXIMO) {
            return;
        }
        Point celda = mapa.celdaLibre(azar);
        double x = (double) celda.x * Mapa.CELDA;
        double y = (double) celda.y * Mapa.CELDA;
        if (Math.hypot(x - bombera.getX(), y - bombera.getY()) >= DISTANCIA_SEGURA) {
            enemigos.add(new Enemigo(x, y));
        }
    }

    /** Mueve a los enemigos e indica si alguno alcanzó a la bombera. */
    boolean perseguir(Bombera bombera, double segundos) {
        boolean alcanzada = false;
        for (Enemigo enemigo : enemigos) {
            enemigo.perseguir(bombera, segundos);
            if (!enemigo.estaApareciendo() && enemigo.caja().intersects(bombera.caja())) {
                alcanzada = true;
            }
        }
        enemigos.removeIf(Enemigo::haTerminado);
        return alcanzada;
    }

    List<Enemigo> getEnemigos() {
        return List.copyOf(enemigos);
    }
}
