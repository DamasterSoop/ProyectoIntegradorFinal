package mx.edu.uvm.redcero.logica;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.security.SecureRandom;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

import mx.edu.uvm.redcero.edificio.Mapa;
import mx.edu.uvm.redcero.objetos.Recolectable;
import mx.edu.uvm.redcero.personajes.Bombera;
import mx.edu.uvm.redcero.personajes.Enemigo;
import mx.edu.uvm.redcero.tareas.Estacion;
import mx.edu.uvm.redcero.tareas.Tarea;

/**
 * Reglas de la partida: coordina a los gestores y decide puntos y vidas.
 * La usan varios hilos, así que cada acceso pasa por métodos synchronized.
 */
public class LogicaJuego {

    private static final int PUNTOS_TAREA = 100;

    private final Mapa mapa = new Mapa();
    private final EstadoJuego estado = new EstadoJuego();
    private final Random azar = new SecureRandom();
    private final ControlTeclado teclado = new ControlTeclado();
    private final GestorEnemigos enemigos = new GestorEnemigos();
    private final GestorObjetos objetos = new GestorObjetos();
    private final GestorTareas tareas = new GestorTareas(mapa);
    private final Bombera bombera;
    private final Consumer<Suceso> avisar;
    private double reloj;

    /** Partida sin sonido. */
    public LogicaJuego() {
        this(suceso -> { });
    }

    public LogicaJuego(Consumer<Suceso> avisar) {
        this.avisar = avisar;
        Point inicio = mapa.buscar('B').get(0);
        bombera = new Bombera((double) inicio.x * Mapa.CELDA, (double) inicio.y * Mapa.CELDA);
    }

    public synchronized void actualizar(double segundos) {
        if (estado.estaTerminado()) {
            return;
        }
        reloj += segundos;
        bombera.avanzarTiempo(segundos);
        tareas.avanzarEstaciones(segundos);
        // Durante un minijuego los enemigos se quedan quietos y no hacen daño.
        if (tareas.hayTarea()) {
            tareas.actualizar(segundos);
            aplicarResultado();
            return;
        }
        bombera.mover(teclado.horizontal(), teclado.vertical(), segundos, mapa);
        recogerObjetos();
        if (enemigos.perseguir(bombera, segundos) || pisaFuego()) {
            recibirGolpe();
        }
    }

    public synchronized void presionar(int codigo) {
        teclado.presionar(codigo);
        if (tareas.hayTarea()) {
            tareas.teclaPresionada(codigo);
            aplicarResultado();
        } else if (codigo == KeyEvent.VK_E && tareas.abrir(bombera.caja(), azar)) {
            teclado.soltarTodo();
        }
    }

    public synchronized void soltar(int codigo) {
        teclado.soltar(codigo);
    }

    public synchronized void soltarTodo() {
        teclado.soltarTodo();
    }

    public synchronized void generarEnemigo() {
        if (!tareas.hayTarea()) {
            enemigos.generar(mapa, azar, bombera);
        }
    }

    public synchronized void generarObjeto() {
        objetos.generar(mapa, azar);
    }

    private void recogerObjetos() {
        for (Recolectable objeto : objetos.recoger(bombera.caja())) {
            estado.sumarPuntos(objeto.tipo().getPuntos());
            avisar.accept(Suceso.OBJETO);
        }
    }

    private boolean pisaFuego() {
        Rectangle caja = bombera.caja();
        return mapa.simboloEn((int) caja.getCenterX() / Mapa.CELDA,
                (int) caja.getCenterY() / Mapa.CELDA) == 'F';
    }

    private void recibirGolpe() {
        if (!bombera.estaProtegida()) {
            perderVida();
            bombera.protegerUnMomento();
        }
    }

    /** El último golpe no suena aquí: la pantalla final reproduce el game over. */
    private void perderVida() {
        estado.quitarVida();
        if (!estado.estaTerminado()) {
            avisar.accept(Suceso.GOLPE);
        }
    }

    private void aplicarResultado() {
        Tarea.Resultado resultado = tareas.recogerResultado();
        if (resultado == Tarea.Resultado.EN_CURSO) {
            return;
        }
        if (resultado == Tarea.Resultado.COMPLETADA) {
            estado.sumarPuntos(PUNTOS_TAREA);
            avisar.accept(Suceso.TAREA);
        } else if (resultado == Tarea.Resultado.FALLADA) {
            perderVida();
        }
        // Unos segundos de ventaja para alejarse de un enemigo que quedó cerca.
        bombera.protegerUnMomento();
    }

    public synchronized Estacion estacionCercana() {
        return tareas.cercana(bombera.caja());
    }

    public Mapa getMapa() {
        return mapa;
    }

    public EstadoJuego getEstado() {
        return estado;
    }

    public synchronized Bombera getBombera() {
        return bombera;
    }

    public synchronized Tarea getTareaActual() {
        return tareas.getTareaActual();
    }

    public synchronized List<Estacion> getEstaciones() {
        return tareas.getEstaciones();
    }

    public synchronized List<Enemigo> getEnemigos() {
        return enemigos.getEnemigos();
    }

    public synchronized List<Recolectable> getObjetos() {
        return objetos.getObjetos();
    }

    public synchronized double getReloj() {
        return reloj;
    }
}
