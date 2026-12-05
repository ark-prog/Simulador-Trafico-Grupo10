package pe.grupo10.trafico;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Simulacion simulacion = new Simulacion();

        int opcion;

        System.out.println("====================================");
        System.out.println("       SIMULADOR DE TRAFICO");
        System.out.println("              GRUPO 10");
        System.out.println("====================================");

        do {
            System.out.println("\n1. Registrar vehiculo");
            System.out.println("2. Mostrar colas y semaforo");
            System.out.println("3. Ejecutar un paso de simulacion");
            System.out.println("4. Mostrar estadisticas");
            System.out.println("5. Mostrar historial de vehiculos atendidos");
            System.out.println("0. Salir");

            opcion = leerEntero(teclado, "Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarVehiculo(teclado, simulacion);
                    break;
                case 2:
                    simulacion.mostrarEstado();
                    break;
                case 3:
                    simulacion.ejecutarPaso();
                    break;
                case 4:
                    simulacion.mostrarEstadisticas();
                    break;
                case 5:
                    simulacion.mostrarHistorial();
                    break;
                case 0:
                    System.out.println("Fin del simulador.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        teclado.close();
    }

    private static void registrarVehiculo(Scanner teclado, Simulacion simulacion) {
        System.out.println("\n1. Norte  2. Sur  3. Este  4. Oeste");
        int opcion = leerEntero(teclado, "Direccion: ");

        String direccion = "";

        switch (opcion) {
            case 1:
                direccion = "Norte";
                break;
            case 2:
                direccion = "Sur";
                break;
            case 3:
                direccion = "Este";
                break;
            case 4:
                direccion = "Oeste";
                break;
            default:
                System.out.println("Direccion no valida.");
                return;
        }

        simulacion.registrarVehiculo(direccion);
    }

    private static int leerEntero(Scanner teclado, String mensaje) {
        while (true) {
            System.out.print(mensaje);

            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero.");
            }
        }
    }
}
