package mx.edu.uvm.redcero.interfaz;

import java.awt.CardLayout;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.nio.file.Path;

import javax.swing.JFrame;
import javax.swing.JPanel;

import mx.edu.uvm.redcero.audio.Sonidos;
import mx.edu.uvm.redcero.logica.Suceso;
import mx.edu.uvm.redcero.puntajes.TableroPuntajes;

/** Ventana a pantalla completa que cambia entre las pantallas del juego. */
public class Ventana extends JFrame {

    private static final long serialVersionUID = 1L;

    private final transient Sonidos sonidos = new Sonidos();
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenido = new JPanel(tarjetas);
    private final PantallaMenu menu;
    private final PanelJuego juego;
    private final PantallaTablero marcador;
    private final PantallaFin fin;

    public Ventana() {
        super("Atmósfera Crítica: Red Cero");
        TableroPuntajes tablero = new TableroPuntajes(
                Path.of(System.getProperty("user.home"), ".redcero", "puntajes.json"));
        menu = new PantallaMenu(this);
        juego = new PanelJuego(this, sonidos::reproducir);
        marcador = new PantallaTablero(this, tablero);
        fin = new PantallaFin(this, tablero);
        contenido.add(menu, "menu");
        contenido.add(juego, "juego");
        contenido.add(marcador, "tablero");
        contenido.add(fin, "fin");
        add(contenido);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setUndecorated(true);
    }

    public void mostrar() {
        GraphicsDevice pantalla = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        if (pantalla.isFullScreenSupported()) {
            pantalla.setFullScreenWindow(this);
        } else {
            setExtendedState(MAXIMIZED_BOTH);
            setVisible(true);
        }
        verMenu();
    }

    private void cambiar(String nombre, Pantalla pantalla) {
        tarjetas.show(contenido, nombre);
        pantalla.alMostrar();
    }

    public void verMenu() {
        sonidos.iniciarMusica();
        cambiar("menu", menu);
    }

    public void jugar() {
        sonidos.iniciarMusica();
        cambiar("juego", juego);
        juego.iniciar();
    }

    public void verTablero() {
        cambiar("tablero", marcador);
    }

    public void verFin(int puntos) {
        sonidos.detenerMusica();
        sonidos.reproducir(Suceso.GAME_OVER);
        fin.preparar(puntos);
        cambiar("fin", fin);
    }

    public void salir() {
        juego.detener();
        sonidos.cerrar();
        dispose();
    }
}
