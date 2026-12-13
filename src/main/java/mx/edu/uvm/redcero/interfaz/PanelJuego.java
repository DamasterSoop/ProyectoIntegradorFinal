package mx.edu.uvm.redcero.interfaz;

import java.awt.Graphics2D;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.function.Consumer;

import javax.swing.SwingUtilities;

import mx.edu.uvm.redcero.hilos.Partida;
import mx.edu.uvm.redcero.logica.LogicaJuego;
import mx.edu.uvm.redcero.logica.Suceso;

/** Panel de la partida: pasa el teclado a la lógica y la dibuja. */
public class PanelJuego extends Pantalla {

    private static final long serialVersionUID = 1L;

    private final transient Ventana ventana;
    private final transient Consumer<Suceso> avisar;
    private transient LogicaJuego logica;
    private transient Partida partida;

    public PanelJuego(Ventana ventana, Consumer<Suceso> avisar) {
        this.ventana = ventana;
        this.avisar = avisar;
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                presionar(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                if (logica != null) {
                    logica.soltar(e.getKeyCode());
                }
            }
        });
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (logica != null) {
                    logica.soltarTodo();
                }
            }
        });
    }

    public void iniciar() {
        detener();
        LogicaJuego nueva = new LogicaJuego(avisar);
        logica = nueva;
        partida = new Partida(nueva, this::repaint,
                () -> SwingUtilities.invokeLater(() -> terminar(nueva)));
        partida.iniciar();
    }

    public void detener() {
        if (partida != null) {
            partida.detener();
        }
    }

    private void presionar(int codigo) {
        if (codigo == KeyEvent.VK_ESCAPE && logica.getTareaActual() == null) {
            detener();
            ventana.verMenu();
        } else {
            logica.presionar(codigo);
        }
    }

    private void terminar(LogicaJuego terminada) {
        // Se ignora el aviso si mientras tanto se salió o se empezó otra partida.
        if (terminada == logica && isShowing()) {
            detener();
            ventana.verFin(terminada.getEstado().getPuntos());
        }
    }

    @Override
    protected void dibujar(Graphics2D g) {
        if (logica == null) {
            return;
        }
        // El candado evita que los hilos cambien la partida a medio dibujo.
        synchronized (logica) {
            DibujoMundo.dibujar(g, logica);
            DibujoBarra.dibujar(g, logica);
            if (logica.getTareaActual() != null) {
                DibujoTarea.dibujar(g, logica.getTareaActual());
            }
        }
    }
}
