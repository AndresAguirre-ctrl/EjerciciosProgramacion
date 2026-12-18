package Ejercicio1;

import java.util.List;

/**
 * <p>Clase que contiene los métodos para hacer operaciones de una lista de números predefinida.</p>
 * <p>Lo que hace es: </p>
 * <p>1. Mostrar todos los números de la lista.</p>
 * <p>2. Calcular y mostrar la suma de todos los elementos.</p>
 * <p>3. Calcular la media.</p>
 * <p>4. Mostrar el número mayor y el menor.</p>
 * <p>5. Contar cuántos números son pares y cuántos impares.</p>
 * @author Andrés Aguirre
 * @version 1.0.0
 */
public class OperacionesLista {

    private OperacionesLista(){
    }

    /**
     * <p>Este método calcula una suma.</p>
     * @param lista Lista de números.
     * @return la suma de los números.
     */
    public static int calcularSuma(List<Integer> lista) {
        int suma = 0;
        for (int num : lista) {
            suma += num;
        }
        return suma;
    }

    /**
     * <p>Este método calcula la media de los números.</p>
     * @param lista Lista de números.
     * @return la media de la lista de números.
     */
    public static double calcularMedia(List<Integer> lista) {
        if (lista.isEmpty()) {
            return 0.0;
        }
        return (double) calcularSuma(lista) / lista.size();
    }

    /**
     * <p>Este método obtiene el número mayor de la lista de números.</p>
     * @param lista Lista de números
     * @return el número mayor de la lista de números.
     */
    public static int obtenerMaximo(List<Integer> lista) {
        int max = lista.get(0);
        for (int num : lista) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    /**
     * <p>Este método obtiene el número menor de la lista de números.</p>
     * @param lista Lista de números
     * @return el número menor de la lista de números.
     */
    public static int obtenerMinimo(List<Integer> lista) {
        int min = lista.get(0);
        for (int num : lista) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    /**
     * <p>Este método cuenta cuántos número son pares y cuántos impares.</p>
     * @param lista Lista de números
     */
    public static void contarParesImpares(List<Integer> lista) {
        int pares = 0;
        int impares = 0;
        for (int num : lista) {
            if (num % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }
        System.out.println("5. Números pares: " + pares + " | Números impares: " + impares);
    }
}

