import java.util.Random;

public class OlimpiadasOrdenacion {

    // Configuración solicitada por la guía
    static final int REPETICIONES = 10;
    static final int[] TAMANOS = {10_000, 100_000, 1_000_000};
    static final long OPERACIONES_ANUALES = 1_000_000_000L;

    // Límites de seguridad para no congelar el computador.
    // Si el docente exige ejecutar Bubble en 100.000 o 1.000.000, cambiar a true.
    static boolean ejecutarBubbleGrande = false;
    static final int LIMITE_BUBBLE = 10_000;

    // Quick Sort con primer pivote sobre arreglos ordenados se degrada a O(n^2)
    // y su altura tiende a n. Para n grande puede causar StackOverflowError.
    static final int LIMITE_QUICK_PRIMER_PIVOTE = 10_000;

    enum EstadoDatos {
        ALEATORIO, ORDENADO, INVERSO
    }

    static class Altura {
        int max = 0;
    }

    static class Resultado {
        boolean ejecutado;
        double promedioNs;
        int alturaFinal;
        String nota;

        Resultado(boolean ejecutado, double promedioNs, int alturaFinal, String nota) {
            this.ejecutado = ejecutado;
            this.promedioNs = promedioNs;
            this.alturaFinal = alturaFinal;
            this.nota = nota;
        }
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("full")) {
            ejecutarBubbleGrande = true;
        }

        System.out.println("LABORATORIO: OLIMPIADAS DE LA ORDENACION");
        System.out.println("Repeticiones por prueba: " + REPETICIONES);
        System.out.println("Medicion: System.nanoTime()\n");

        for (EstadoDatos estado : EstadoDatos.values()) {
            System.out.println("==============================================================");
            System.out.println("ESTADO DE DATOS: " + estado);
            System.out.println("==============================================================");
            imprimirEncabezadoTabla();

            for (int n : TAMANOS) {
                int[] base = generarArreglo(n, estado);

                Resultado bubble = medir("Bubble Sort", base, estado);
                Resultado merge = medir("Merge Sort", base, estado);
                Resultado quickRandom = medir("Quick Sort Random", base, estado);
                Resultado quickPrimerPivote = medir("Quick Sort Primer Pivote", base, estado);

                imprimirFila(n, "Bubble Sort", bubble);
                imprimirFila(n, "Merge Sort", merge);
                imprimirFila(n, "Quick Sort Random", quickRandom);
                imprimirFila(n, "Quick Sort Primer Pivote", quickPrimerPivote);

                calcularCO2(n, estado, bubble, quickRandom);
                System.out.println();
            }
        }

        imprimirConclusionTeorica();
    }

    static void imprimirEncabezadoTabla() {
        System.out.printf("%-12s | %-25s | %-18s | %-12s | %-25s%n",
                "n", "Algoritmo", "Media 10 ejec.", "Altura h", "Nota");
        System.out.println("----------------------------------------------------------------------------------------------");
    }

    static void imprimirFila(int n, String algoritmo, Resultado r) {
        String tiempo = r.ejecutado ? formatearTiempo(r.promedioNs) : "No ejecutado";
        String altura = r.alturaFinal < 0 ? "N/A" : String.valueOf(r.alturaFinal);

        System.out.printf("%-12d | %-25s | %-18s | %-12s | %-25s%n",
                n, algoritmo, tiempo, altura, r.nota);
    }

    static Resultado medir(String algoritmo, int[] base, EstadoDatos estado) {
        int n = base.length;

        if (algoritmo.equals("Bubble Sort") && n > LIMITE_BUBBLE && !ejecutarBubbleGrande) {
            return new Resultado(false, 0, -1,
                    "Omitido: O(n^2) muy costoso");
        }

        if (algoritmo.equals("Quick Sort Primer Pivote") && n > LIMITE_QUICK_PRIMER_PIVOTE) {
            return new Resultado(false, 0, n,
                    "Omitido: h tiende a n");
        }

        long sumaTiempos = 0;
        int mayorAltura = 0;

        try {
            for (int i = 1; i <= REPETICIONES; i++) {
                int[] copia = copiarArreglo(base);
                Altura altura = new Altura();

                long inicio = System.nanoTime();

                switch (algoritmo) {
                    case "Bubble Sort":
                        bubbleSort(copia);
                        altura.max = -1;
                        break;

                    case "Merge Sort":
                        int[] auxiliar = new int[copia.length];
                        mergeSort(copia, auxiliar, 0, copia.length - 1, 1, altura);
                        break;

                    case "Quick Sort Random":
                        quickSortRandom(copia, 0, copia.length - 1, new Random(1000 + i), 1, altura);
                        break;

                    case "Quick Sort Primer Pivote":
                        quickSortPrimerPivote(copia, 0, copia.length - 1, 1, altura);
                        break;
                }

                long fin = System.nanoTime();
                sumaTiempos += (fin - inicio);

                if (!estaOrdenado(copia)) {
                    throw new RuntimeException("El arreglo no quedo ordenado en " + algoritmo);
                }

                if (altura.max > mayorAltura) {
                    mayorAltura = altura.max;
                }
            }

            double promedio = sumaTiempos / (double) REPETICIONES;
            String nota = "Correcto";
            if (algoritmo.equals("Bubble Sort")) {
                mayorAltura = -1;
            }
            return new Resultado(true, promedio, mayorAltura, nota);

        } catch (StackOverflowError e) {
            return new Resultado(false, 0, n,
                    "StackOverflow: h muy alta");
        }
    }

    static int[] generarArreglo(int n, EstadoDatos estado) {
        int[] arreglo = new int[n];
        Random random = new Random(12345);

        for (int i = 0; i < n; i++) {
            if (estado == EstadoDatos.ALEATORIO) {
                arreglo[i] = random.nextInt(n * 10);
            } else if (estado == EstadoDatos.ORDENADO) {
                arreglo[i] = i;
            } else {
                arreglo[i] = n - i;
            }
        }
        return arreglo;
    }

    static int[] copiarArreglo(int[] original) {
        int[] copia = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            copia[i] = original[i];
        }
        return copia;
    }

    static boolean estaOrdenado(int[] arreglo) {
        for (int i = 1; i < arreglo.length; i++) {
            if (arreglo[i - 1] > arreglo[i]) {
                return false;
            }
        }
        return true;
    }

    // Bubble Sort optimizado: si el arreglo ya esta ordenado termina antes.
    static void bubbleSort(int[] arreglo) {
        boolean huboCambio = true;
        int n = arreglo.length;

        for (int i = 0; i < n - 1 && huboCambio; i++) {
            huboCambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    huboCambio = true;
                }
            }
        }
    }

    // Merge Sort: divide el arreglo y luego une las partes ordenadas.
    static void mergeSort(int[] arreglo, int[] auxiliar, int izquierda, int derecha, int nivel, Altura altura) {
        if (nivel > altura.max) {
            altura.max = nivel;
        }

        if (izquierda < derecha) {
            int medio = (izquierda + derecha) / 2;
            mergeSort(arreglo, auxiliar, izquierda, medio, nivel + 1, altura);
            mergeSort(arreglo, auxiliar, medio + 1, derecha, nivel + 1, altura);
            merge(arreglo, auxiliar, izquierda, medio, derecha);
        }
    }

    static void merge(int[] arreglo, int[] auxiliar, int izquierda, int medio, int derecha) {
        int i = izquierda;
        int j = medio + 1;
        int k = izquierda;

        while (i <= medio && j <= derecha) {
            if (arreglo[i] <= arreglo[j]) {
                auxiliar[k] = arreglo[i];
                i++;
            } else {
                auxiliar[k] = arreglo[j];
                j++;
            }
            k++;
        }

        while (i <= medio) {
            auxiliar[k] = arreglo[i];
            i++;
            k++;
        }

        while (j <= derecha) {
            auxiliar[k] = arreglo[j];
            j++;
            k++;
        }

        for (int x = izquierda; x <= derecha; x++) {
            arreglo[x] = auxiliar[x];
        }
    }

    // Quick Sort con pivote aleatorio. Ayuda a evitar la degradacion en datos ordenados.
    static void quickSortRandom(int[] arreglo, int izquierda, int derecha, Random random, int nivel, Altura altura) {
        if (izquierda < derecha) {
            if (nivel > altura.max) {
                altura.max = nivel;
            }

            int pivoteAleatorio = izquierda + random.nextInt(derecha - izquierda + 1);
            intercambiar(arreglo, izquierda, pivoteAleatorio);

            int posicionPivote = particionarPrimerPivote(arreglo, izquierda, derecha);

            quickSortRandom(arreglo, izquierda, posicionPivote - 1, random, nivel + 1, altura);
            quickSortRandom(arreglo, posicionPivote + 1, derecha, random, nivel + 1, altura);
        }
    }

    // Quick Sort con primer elemento como pivote.
    // En un arreglo ordenado o inverso puede generar altura cercana a n.
    static void quickSortPrimerPivote(int[] arreglo, int izquierda, int derecha, int nivel, Altura altura) {
        if (izquierda < derecha) {
            if (nivel > altura.max) {
                altura.max = nivel;
            }

            int posicionPivote = particionarPrimerPivote(arreglo, izquierda, derecha);

            quickSortPrimerPivote(arreglo, izquierda, posicionPivote - 1, nivel + 1, altura);
            quickSortPrimerPivote(arreglo, posicionPivote + 1, derecha, nivel + 1, altura);
        }
    }

    static int particionarPrimerPivote(int[] arreglo, int izquierda, int derecha) {
        int pivote = arreglo[izquierda];
        int i = izquierda + 1;

        for (int j = izquierda + 1; j <= derecha; j++) {
            if (arreglo[j] < pivote) {
                intercambiar(arreglo, i, j);
                i++;
            }
        }

        intercambiar(arreglo, izquierda, i - 1);
        return i - 1;
    }

    static void intercambiar(int[] arreglo, int i, int j) {
        int temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }

    static String formatearTiempo(double ns) {
        double ms = ns / 1_000_000.0;
        if (ms < 1) {
            return String.format("%.4f ms", ms);
        }
        return String.format("%.2f ms", ms);
    }

    static void calcularCO2(int n, EstadoDatos estado, Resultado bubble, Resultado quickRandom) {
        if (bubble.ejecutado && quickRandom.ejecutado) {
            double ahorroNs = bubble.promedioNs - quickRandom.promedioNs;
            double ahorroSegPorOrdenacion = ahorroNs / 1_000_000_000.0;
            double ahorroSegAnual = ahorroSegPorOrdenacion * OPERACIONES_ANUALES;

            double energiaKJ = 0.065 * ahorroSegAnual;
            double co2Gramos = energiaKJ * 0.5;
            double co2Kg = co2Gramos / 1000.0;

            System.out.printf("Ahorro estimado CO2 al migrar Bubble -> Quick Random para n=%d y datos %s: %.4f kg CO2/anio%n",
                    n, estado, co2Kg);
        } else {
            System.out.println("Ahorro CO2 no calculado: Bubble no fue ejecutado para este tamano.");
        }
    }

    static void imprimirConclusionTeorica() {
        System.out.println("==============================================================");
        System.out.println("CONCLUSION TEORICA");
        System.out.println("==============================================================");
        System.out.println("Bubble Sort puede ser O(n) si el arreglo ya esta ordenado, pero en promedio y peor caso es O(n^2).");
        System.out.println("Merge Sort mantiene O(n log n) porque divide el arreglo en mitades y su altura h se aproxima a log2(n).");
        System.out.println("Quick Sort Random normalmente trabaja en O(n log n), porque el pivote aleatorio ayuda a equilibrar la recursion.");
        System.out.println("Quick Sort con primer pivote sobre datos ordenados se degrada: el arbol recursivo se vuelve unilateral y h tiende a n.");
        System.out.println("Desde la computacion verde, elegir algoritmos eficientes reduce tiempo de CPU, energia consumida y emisiones de CO2.");
    }
}
