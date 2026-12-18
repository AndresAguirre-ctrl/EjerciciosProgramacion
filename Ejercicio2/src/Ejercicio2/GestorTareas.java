package Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class GestorTareas {

    private List<String> tareas;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
    }

    public void mostrarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
            return;
        }
        System.out.println("\n--- LISTA DE TAREAS ---");
        for (int i = 0; i < tareas.size(); i++) {
            // Se muestra i + 1 para que al usuario le resulte más natural (empezando en 1)
            System.out.println((i + 1) + ". " + tareas.get(i));
        }
    }

    public void anadirTarea(String tarea) {
        if (tarea == null || tarea.trim().isEmpty()) {
            System.out.println("Error: La tarea no puede estar vacía.");
            return;
        }
        tareas.add(tarea.trim());
        System.out.println("Tarea añadida correctamente.");
    }

    public void eliminarTarea(int posicionUsuario) {
        int indice = posicionUsuario - 1;
        if (esPosicionValida(indice)) {
            String eliminada = tareas.remove(indice);
            System.out.println("Tarea eliminada: \"" + eliminada + "\"");
        } else {
            System.out.println("Error: Posición no válida.");
        }
    }

    public boolean existeTarea(String tareaBuscada) {
        for (String t : tareas) {
            if (t.equalsIgnoreCase(tareaBuscada.trim())) {
                return true;
            }
        }
        return false;
    }

    public void modificarTarea(int posicionUsuario, String nuevoContenido) {
        int indice = posicionUsuario - 1;
        if (!esPosicionValida(indice)) {
            System.out.println("Error: Posición no válida.");
            return;
        }
        if (nuevoContenido == null || nuevoContenido.trim().isEmpty()) {
            System.out.println("Error: El nuevo contenido no puede estar vacío.");
            return;
        }
        tareas.set(indice, nuevoContenido.trim());
        System.out.println("Tarea modificada correctamente.");
    }

    public int obtenerTotalTareas() {
        return tareas.size();
    }

    private boolean esPosicionValida(int indice) {
        return indice >= 0 && indice < tareas.size();
    }
}

