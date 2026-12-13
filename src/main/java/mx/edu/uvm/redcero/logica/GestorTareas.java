package mx.edu.uvm.redcero.logica;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import mx.edu.uvm.redcero.edificio.Mapa;
import mx.edu.uvm.redcero.tareas.Estacion;
import mx.edu.uvm.redcero.tareas.Tarea;

/** Administra las estaciones del mapa y el minijuego que esté abierto. */
class GestorTareas {

    private static final int ALCANCE = 10;

    private final List<Estacion> estaciones = new ArrayList<>();
    private Tarea tareaActual;
    private Estacion estacionActual;

    GestorTareas(Mapa mapa) {
        for (char tipo : new char[] {'C', 'I', 'G'}) {
            for (Point celda : mapa.buscar(tipo)) {
                estaciones.add(new Estacion(tipo, celda.x, celda.y));
            }
        }
    }

    void avanzarEstaciones(double segundos) {
        estaciones.forEach(e -> e.avanzarTiempo(segundos));
    }

    boolean hayTarea() {
        return tareaActual != null;
    }

    /** Estación activa junto a la caja, o null si no hay ninguna. */
    Estacion cercana(Rectangle caja) {
        Rectangle alcance = new Rectangle(caja);
        alcance.grow(ALCANCE, ALCANCE);
        return estaciones.stream()
                .filter(Estacion::estaActiva)
                .filter(e -> alcance.intersects(e.getColumna() * (double) Mapa.CELDA,
                        e.getFila() * (double) Mapa.CELDA, Mapa.CELDA, Mapa.CELDA))
                .findFirst()
                .orElse(null);
    }

    /** Abre el minijuego de la estación cercana, si hay una. */
    boolean abrir(Rectangle caja, Random azar) {
        Estacion estacion = cercana(caja);
        if (estacion == null) {
            return false;
        }
        estacionActual = estacion;
        tareaActual = estacion.crearTarea(azar);
        return true;
    }

    void actualizar(double segundos) {
        tareaActual.actualizar(segundos);
    }

    /** ESC cierra el minijuego sin castigo. */
    void teclaPresionada(int codigo) {
        if (codigo == KeyEvent.VK_ESCAPE) {
            cerrar();
        } else {
            tareaActual.teclaPresionada(codigo);
        }
    }

    /** Si el minijuego ya terminó lo cierra y devuelve su resultado; si no, EN_CURSO. */
    Tarea.Resultado recogerResultado() {
        if (tareaActual == null || tareaActual.getResultado() == Tarea.Resultado.EN_CURSO) {
            return Tarea.Resultado.EN_CURSO;
        }
        Tarea.Resultado resultado = tareaActual.getResultado();
        estacionActual.desactivar();
        cerrar();
        return resultado;
    }

    private void cerrar() {
        tareaActual = null;
        estacionActual = null;
    }

    Tarea getTareaActual() {
        return tareaActual;
    }

    List<Estacion> getEstaciones() {
        return List.copyOf(estaciones);
    }
}
