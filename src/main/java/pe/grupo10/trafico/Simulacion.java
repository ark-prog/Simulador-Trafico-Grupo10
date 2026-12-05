package pe.grupo10.trafico;

import java.util.ArrayList;
import java.util.List;

public class Simulacion {
    private final Carril norte = new Carril("Norte");
    private final Carril sur = new Carril("Sur");
    private final Carril este = new Carril("Este");
    private final Carril oeste = new Carril("Oeste");

    private final Semaforo semaforo = new Semaforo();

    // Aquí guardamos los vehículos que ya fueron atendidos.
    private final List<String> historial = new ArrayList<>();

    private int tiempoActual;
    private int vehiculosAtendidos;
    private int sumaTiemposEspera;

    public void registrarVehiculo(String direccion) {
        Vehiculo vehiculo = new Vehiculo(tiempoActual);
        Carril carril = obtenerCarril(direccion);

        carril.agregarVehiculo(vehiculo);
        System.out.println(vehiculo + " registrado en " + direccion + ".");
    }

    private Carril obtenerCarril(String direccion) {
        if (direccion.equalsIgnoreCase("Norte")) {
            return norte;
        } else if (direccion.equalsIgnoreCase("Sur")) {
            return sur;
        } else if (direccion.equalsIgnoreCase("Este")) {
            return este;
        } else if (direccion.equalsIgnoreCase("Oeste")) {
            return oeste;
        }

        return null;
    }

    public void mostrarEstado() {
        System.out.println("\n--- ESTADO DE LA INTERSECCION ---");
        System.out.println("Tiempo simulado: " + tiempoActual);
        System.out.println("Semaforo: " + semaforo.descripcion());

        mostrarCarril(norte);
        mostrarCarril(sur);
        mostrarCarril(este);
        mostrarCarril(oeste);

        System.out.println("Total en espera: " + totalEnEspera());
    }

    private void mostrarCarril(Carril carril) {
        System.out.println(carril.getDireccion() + ": "
                + carril.cantidadEnEspera() + " en espera. "
                + carril.mostrarVehiculos());
    }

    public void ejecutarPaso() {
        tiempoActual++;

        System.out.println("\nPaso " + tiempoActual
                + " | Fase: " + semaforo.getFaseActual());

        atenderVehiculo(norte);
        atenderVehiculo(sur);
        atenderVehiculo(este);
        atenderVehiculo(oeste);

        semaforo.cambiarFase();
        System.out.println("Cambio de semaforo: " + semaforo.descripcion());
    }

    private void atenderVehiculo(Carril carril) {
        if (semaforo.permitePaso(carril.getDireccion())
                && !carril.estaVacio()) {

            Vehiculo vehiculo = carril.atenderVehiculo();
            int espera = vehiculo.calcularEspera(tiempoActual);

            vehiculosAtendidos++;
            sumaTiemposEspera += espera;

            String registro = "Vehiculo #" + vehiculo.getId()
                    + " | Direccion: " + carril.getDireccion()
                    + " | Llegada: " + vehiculo.getTiempoLlegada()
                    + " | Atencion: " + tiempoActual
                    + " | Espera: " + espera;

            historial.add(registro);

            System.out.println("Vehiculo #" + vehiculo.getId()
                    + " paso desde " + carril.getDireccion()
                    + ". Espera: " + espera + " unidades.");
        }
    }

    public void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL DE VEHICULOS ATENDIDOS ---");

        if (historial.isEmpty()) {
            System.out.println("Todavia no se atendieron vehiculos.");
        } else {
            for (String registro : historial) {
                System.out.println(registro);
            }
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("\n--- ESTADISTICAS ---");
        System.out.println("Tiempo simulado: " + tiempoActual);
        System.out.println("Vehiculos atendidos: " + vehiculosAtendidos);
        System.out.println("Vehiculos en espera: " + totalEnEspera());

        if (vehiculosAtendidos == 0) {
            System.out.println("Promedio de espera: aun no hay vehiculos atendidos.");
        } else {
            double promedio = (double) sumaTiemposEspera / vehiculosAtendidos;
            System.out.printf("Tiempo promedio de espera: %.2f unidades%n", promedio);
        }
    }

    private int totalEnEspera() {
        return norte.cantidadEnEspera()
                + sur.cantidadEnEspera()
                + este.cantidadEnEspera()
                + oeste.cantidadEnEspera();
    }
}
