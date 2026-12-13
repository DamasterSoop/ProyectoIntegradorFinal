package mx.edu.uvm.redcero.logica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EstadoJuegoTest {

    @Test
    void terminaAlPerderTodasLasVidas() {
        EstadoJuego estado = new EstadoJuego();
        for (int i = 0; i < EstadoJuego.VIDAS_INICIALES + 1; i++) {
            estado.quitarVida();
        }
        assertEquals(0, estado.getVidas());
        assertTrue(estado.estaTerminado());
    }

    @Test
    void sumaPuntosDesdeVariosHilos() throws InterruptedException {
        EstadoJuego estado = new EstadoJuego();
        Runnable suma = () -> {
            for (int i = 0; i < 1000; i++) {
                estado.sumarPuntos(1);
            }
        };
        Thread uno = new Thread(suma);
        Thread dos = new Thread(suma);
        uno.start();
        dos.start();
        uno.join();
        dos.join();
        assertEquals(2000, estado.getPuntos());
    }

    @Test
    void rechazaPuntosNegativos() {
        EstadoJuego estado = new EstadoJuego();
        assertThrows(IllegalArgumentException.class, () -> estado.sumarPuntos(-1));
    }
}
