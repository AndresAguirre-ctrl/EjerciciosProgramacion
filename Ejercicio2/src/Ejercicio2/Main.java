package Ejercicio2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, introduce un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    gestor.mostrarTareas();
                    break;

                case 2:
                    System.out.print("Escribe la nueva tarea: ");
                    String nuevaTarea = scanner.nextLine();
                    gestor.anadirTarea(nuevaTarea);
                    break;

                case 3:
                    gestor.mostrarTareas();
                    if (gestor.obtenerTotalTareas() > 0) {
                        System.out.print("Introduce el número de la tarea a eliminar: ");
                        try {
                            int posEliminar = Integer.parseInt(scanner.nextLine());
                            gestor.eliminarTarea(posEliminar);
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número entero.");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Escribe la tarea que quieres buscar: ");
                    String tareaBuscar = scanner.nextLine();
                    if (gestor.existeTarea(tareaBuscar)) {
                        System.out.println("Sí, la tarea está en la lista.");
                    } else {
                        System.out.println("No, esa tarea no se encuentra en la lista.");
                    }
                    break;

                case 5:
                    gestor.mostrarTareas();
                    if (gestor.obtenerTotalTareas() > 0) {
                        try {
                            System.out.print("Introduce el número de la tarea a modificar: ");
                            int posModificar = Integer.parseInt(scanner.nextLine());
                            System.out.print("Escribe el nuevo contenido: ");
                            String nuevoTexto = scanner.nextLine();
                            gestor.modificarTarea(posModificar, nuevoTexto);
                        } catch (NumberFormatException e) {
                            System.out.println("Debes introducir un número entero.");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Total de tareas pendientes: " + gestor.obtenerTotalTareas());
                    break;

                case 0:
                    System.out.println("Saliendo del gestor de tareas...");
                    break;

                default:
                    System.out.println("Opción no reconocida. Inténtalo de nuevo.");
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== GESTOR DE TAREAS ===");
        System.out.println("1. Mostrar todas las tareas");
        System.out.println("2. Añadir una nueva tarea");
        System.out.println("3. Eliminar una tarea");
        System.out.println("4. Comprobar si existe una tarea");
        System.out.println("5. Modificar una tarea");
        System.out.println("6. Mostrar total de tareas");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }
}

