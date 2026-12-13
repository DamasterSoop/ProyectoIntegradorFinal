package mx.edu.uvm.redcero.tareas;

/** Base de los minijuegos. Cada uno recibe teclas y avanza con el tiempo. */
public abstract class Tarea {

    /** Situación del minijuego. */
    public enum Resultado { EN_CURSO, COMPLETADA, FALLADA }

    private double tiempoRestante;
    private Resultado resultado = Resultado.EN_CURSO;

    protected Tarea(double tiempoLimite) {
        this.tiempoRestante = tiempoLimite;
    }

    public void actualizar(double segundos) {
        if (resultado != Resultado.EN_CURSO) {
            return;
        }
        tiempoRestante -= segundos;
        avanzar(segundos);
        if (tiempoRestante <= 0) {
            fallar();
        }
    }

    public void teclaPresionada(int codigo) {
        if (resultado == Resultado.EN_CURSO) {
            procesarTecla(codigo);
        }
    }

    protected void completar() {
        resultado = Resultado.COMPLETADA;
    }

    protected void fallar() {
        resultado = Resultado.FALLADA;
    }

    /** Animación propia de cada minijuego; por defecto no hace nada. */
    protected void avanzar(double segundos) {
        // Solo algunas tareas necesitan moverse con el tiempo.
    }

    protected abstract void procesarTecla(int codigo);

    public abstract String instrucciones();

    public Resultado getResultado() {
        return resultado;
    }

    public double getTiempoRestante() {
        return Math.max(0, tiempoRestante);
    }
}
