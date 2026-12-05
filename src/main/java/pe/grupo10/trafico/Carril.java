package pe.grupo10.trafico;

import java.util.ArrayDeque;
import java.util.Queue;

public class Carril {
    private final String direccion;
    private final Queue<Vehiculo> vehiculos;

    public Carril(String direccion) {
        this.direccion = direccion;
        this.vehiculos = new ArrayDeque<>();
    }

    public String getDireccion() {
        return direccion;
    }

    // offer agrega un vehículo al final de la cola.
    public void agregarVehiculo(Vehiculo vehiculo) {
        vehiculos.offer(vehiculo);
    }

    // poll retira y devuelve el primer vehículo de la cola.
    public Vehiculo atenderVehiculo() {
        return vehiculos.poll();
    }

    public int cantidadEnEspera() {
        return vehiculos.size();
    }

    public boolean estaVacio() {
        return vehiculos.isEmpty();
    }

    public String mostrarVehiculos() {
        if (vehiculos.isEmpty()) {
            return "Sin vehiculos en espera.";
        }
        return vehiculos.toString();
    }
}
