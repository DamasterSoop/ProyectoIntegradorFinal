package mx.edu.uvm.redcero.objetos;

/** Objetos que la bombera puede recoger y los puntos que dan. */
public enum TipoObjeto {
    EXTINTOR(50),
    TANQUE(30),
    CABLE(20);

    private final int puntos;

    TipoObjeto(int puntos) {
        this.puntos = puntos;
    }

    public int getPuntos() {
        return puntos;
    }
}
