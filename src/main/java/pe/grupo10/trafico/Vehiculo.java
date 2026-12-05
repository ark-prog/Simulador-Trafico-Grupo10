package pe.grupo10.trafico;

public class Vehiculo {
    private static int siguienteId = 1;

    private final int id;
    private final int tiempoLlegada;

    public Vehiculo(int tiempoLlegada) {
        this.id = siguienteId;
        siguienteId++;
        this.tiempoLlegada = tiempoLlegada;
    }

    public int getId() {
        return id;
    }

    public int getTiempoLlegada() {
        return tiempoLlegada;
    }

    public int calcularEspera(int tiempoAtencion) {
        return tiempoAtencion - tiempoLlegada;
    }

    @Override
    public String toString() {
        return "Vehiculo #" + id + " (llegada: " + tiempoLlegada + ")";
    }
}
