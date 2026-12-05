# Simulador de Tráfico en una Intersección
Universidad: Universidad Tecnológica del Perú (UTP)
Curso: Algoritmos y Estructuras de Datos
Sección: 19965
Proyecto: Simulador de Tráfico en una Intersección
Grupo: 10
Alumno: Trujillo Moreyra, Piero Ángel
Código: U23248780
Docente: Palomino Iriarte, Edwin 
Año: 2026

## Descripción
Este proyecto simula el funcionamiento de una intersección vehicular mediante el uso de colas FIFO y cambios de semáforo. Permite registrar vehículos, organizarlos por dirección y simular su atención.

## Funcionalidades
- Registrar vehículos por dirección: Norte, Sur, Este y Oeste.
- Mostrar los vehículos en espera.
- Simular los cambios de semáforo.
- Permitir el paso de vehículos según la luz verde.
- Calcular el tiempo promedio de espera.
- Mostrar el historial de vehículos atendidos.

## Estructuras de datos utilizadas
Se utilizan cuatro colas FIFO, implementadas mediante `Queue` y `ArrayDeque` de Java.

## Clases del proyecto
- `Main.java`: menú principal.
- `Vehiculo.java`: representa cada vehículo.
- `Carril.java`: administra los vehículos de cada dirección.
- `Semaforo.java`: controla las fases del semáforo.
- `Simulacion.java`: ejecuta la simulación y calcula las estadísticas.

## Ejecución
Abrir el proyecto en NetBeans, ejecutar la clase `Main.java` y utilizar las opciones del menú de consola.

## Lenguaje
Java

