package Ejercicio1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>(Arrays.asList(12, 5, 23, 8, 15, 5, 30, 12, 7));

        System.out.println("1. Números de la lista: " + numeros);

        int suma = OperacionesLista.calcularSuma(numeros);
        System.out.println("2. Suma total: " + suma);

        double media = OperacionesLista.calcularMedia(numeros);
        System.out.printf("3. Media aritmética: %.2f%n", media);

        int mayor = OperacionesLista.obtenerMaximo(numeros);
        int menor = OperacionesLista.obtenerMinimo(numeros);
        System.out.println("4. Número mayor: " + mayor + " | Número menor: " + menor);

        OperacionesLista.contarParesImpares(numeros);
    }
}

