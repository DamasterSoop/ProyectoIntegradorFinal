package mx.edu.uvm.redcero.puntajes;

/** Error al leer o guardar el tablero de puntajes. */
public class PuntajesException extends Exception {

    private static final long serialVersionUID = 1L;

    public PuntajesException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
