import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class BusquedaLinealBinaria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese el tamaño del arreglo: ");
        int n = sc.nextInt();

        int[] arreglo = new int[n];

        // Generar números aleatorios
        for (int i = 0; i < n; i++) {
            arreglo[i] = random.nextInt(100) + 1;
        }

        System.out.println("\nArreglo generado:");
        mostrarArreglo(arreglo);

        System.out.print("\nIngrese el número que desea buscar: ");
        int numero = sc.nextInt();

        // Búsqueda lineal
        int[] resultadoLineal = busquedaLineal(arreglo, numero);

        // Ordenamos el arreglo para búsqueda binaria
        Arrays.sort(arreglo);

        System.out.println("\nArreglo ordenado:");
        mostrarArreglo(arreglo);

        // Búsqueda binaria
        int[] resultadoBinaria = busquedaBinaria(arreglo, numero);

        System.out.println("\n--- RESULTADOS ---");

        if (resultadoLineal[0] != -1) {
            System.out.println("Búsqueda lineal: encontrado en la posición " + resultadoLineal[0]);
        } else {
            System.out.println("Búsqueda lineal: no encontrado");
        }
        System.out.println("Pasos búsqueda lineal: " + resultadoLineal[1]);

        if (resultadoBinaria[0] != -1) {
            System.out.println("Búsqueda binaria: encontrado en la posición " + resultadoBinaria[0]);
        } else {
            System.out.println("Búsqueda binaria: no encontrado");
        }
        System.out.println("Pasos búsqueda binaria: " + resultadoBinaria[1]);

        // Tabla para graficar en Excel
        System.out.println("\n--- Tabla número de pasos vs. tamaño del array ---");
        System.out.println("Tamaño\tLineal\tBinaria");

        generarTablaGrafica(n);
    }

    public static void mostrarArreglo(int[] arreglo) {

        int limite = 50;

        if (arreglo.length <= limite) {
            for (int i = 0; i < arreglo.length; i++) {
                System.out.print(arreglo[i] + " ");
            }
        } else {
            for (int i = 0; i < limite; i++) {
                System.out.print(arreglo[i] + " ");
            }

            System.out.print("...");

            System.out.println("\nSe muestran solo los primeros 50 valores.");
            System.out.println("Tamaño total del arreglo: " + arreglo.length);
        }

        System.out.println();
    }

    public static int[] busquedaLineal(int[] arreglo, int numero) {

        int pasos = 0;

        for (int i = 0; i < arreglo.length; i++) {
            pasos++;

            if (arreglo[i] == numero) {
                return new int[]{i, pasos};
            }
        }

        return new int[]{-1, pasos};
    }

    public static int[] busquedaBinaria(int[] arreglo, int numero) {

        int inicio = 0;
        int fin = arreglo.length - 1;
        int pasos = 0;

        while (inicio <= fin) {

            pasos++;

            int medio = (inicio + fin) / 2;

            if (arreglo[medio] == numero) {
                return new int[]{medio, pasos};
            } else if (numero < arreglo[medio]) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        return new int[]{-1, pasos};
    }

    public static void generarTablaGrafica(int n) {

        Random random = new Random();

        int[] tamanios = {10, 100, 1000, 10000, 100000};

        for (int t = 0; t < tamanios.length; t++) {

            int tam = tamanios[t];

            if (tam <= n) {

                int[] datos = new int[tam];

                for (int i = 0; i < tam; i++) {
                    datos[i] = random.nextInt(100) + 1;
                }

                int numeroBuscar = -1;

                int[] lineal = busquedaLineal(datos, numeroBuscar);

                Arrays.sort(datos);

                int[] binaria = busquedaBinaria(datos, numeroBuscar);

                System.out.println(tam + "\t" + lineal[1] + "\t" + binaria[1]);
            }
        }

        if (n > 100000) {

            int[] datos = new int[n];

            for (int i = 0; i < n; i++) {
                datos[i] = random.nextInt(100) + 1;
            }

            int numeroBuscar = -1;

            int[] lineal = busquedaLineal(datos, numeroBuscar);

            Arrays.sort(datos);

            int[] binaria = busquedaBinaria(datos, numeroBuscar);

            System.out.println(n + "\t" + lineal[1] + "\t" + binaria[1]);
        }
    }
}