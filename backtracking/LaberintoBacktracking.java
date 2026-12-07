import java.util.ArrayList;
import java.util.Arrays;

public class LaberintoBacktracking {

    static int llamadas;
    static int retrocesos;
    static int profundidadMaxima;

    static final int PARED = 0;
    static final int LIBRE = 1;
    static final int VISITADO = 2;
    static final int CAMINO = 2;

    static ArrayList<Resultado> resultados = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("LABORATORIO DE BACKTRACKING");
        System.out.println("Busqueda de salida en laberintos\n");

        ejecutarPrueba("5x5", crearLaberinto5x5(), 0, 0);

        ejecutarPrueba("10x10", crearLaberinto10x10(), 0, 0);

        ejecutarPrueba("20x20", crearLaberinto20x20(), 0, 0);

        System.out.println("\nRETO 2 - CAMBIO DE ORDEN DE EXPLORACION");

        int[][] ordenAntes = {
                {-1, 0},
                {0, 1},
                {1, 0},
                {0, -1}
        };

        ejecutarPruebaConOrden(
                "Orden anterior",
                crearLaberinto5x5(),
                0,
                0,
                ordenAntes
        );

        int[][] ordenDespues = {
                {0, 1},
                {1, 0},
                {-1, 0},
                {0, -1}
        };

        ejecutarPruebaConOrden(
                "Orden nuevo",
                crearLaberinto5x5(),
                0,
                0,
                ordenDespues
        );

        System.out.println("\nRETO 3 - LABERINTO IMPOSIBLE");

        ejecutarPrueba("Laberinto sin solucion", crearLaberintoImposible(), 0, 0);

        imprimirTablaResultados();
    }

    public static void ejecutarPrueba(String nombre, int[][] laberinto, int filaInicio, int colInicio) {

        int[][] orden = {
                {-1, 0},
                {0, 1},
                {1, 0},
                {0, -1}
        };

        ejecutarPruebaConOrden(nombre, laberinto, filaInicio, colInicio, orden);
    }

    public static void ejecutarPruebaConOrden(String nombre, int[][] laberinto, int filaInicio, int colInicio, int[][] orden) {

        llamadas = 0;
        retrocesos = 0;
        profundidadMaxima = 0;

        long inicio = System.nanoTime();

        boolean solucion = resolverLaberinto(laberinto, filaInicio, colInicio, 0, orden);

        long fin = System.nanoTime();

        double tiempoMs = (fin - inicio) / 1_000_000.0;

        resultados.add(new Resultado(nombre, tiempoMs, llamadas, retrocesos));

        System.out.println("\n-------------------------------------");
        System.out.println("Prueba: " + nombre);
        System.out.println("Solucion encontrada: " + solucion);
        System.out.println("Tiempo: " + tiempoMs + " ms");
        System.out.println("Llamadas recursivas: " + llamadas);
        System.out.println("Retrocesos: " + retrocesos);
        System.out.println("Profundidad maxima: " + profundidadMaxima);

        System.out.println("\nLaberinto final:");
        imprimirLaberinto(laberinto);
    }

    public static boolean resolverLaberinto(int[][] laberinto, int fila, int columna, int profundidad, int[][] orden) {

        llamadas++;

        if (profundidad > profundidadMaxima) {
            profundidadMaxima = profundidad;
        }

        if (!esValido(laberinto, fila, columna)) {
            return false;
        }

        if (fila == laberinto.length - 1 && columna == laberinto[0].length - 1) {
            laberinto[fila][columna] = CAMINO;
            return true;
        }

        laberinto[fila][columna] = VISITADO;

        for (int i = 0; i < orden.length; i++) {

            int nuevaFila = fila + orden[i][0];
            int nuevaColumna = columna + orden[i][1];

            if (resolverLaberinto(laberinto, nuevaFila, nuevaColumna, profundidad + 1, orden)) {
                laberinto[fila][columna] = CAMINO;
                return true;
            }
        }

        retrocesos++;

        return false;
    }

    public static boolean esValido(int[][] laberinto, int fila, int columna) {

        if (fila < 0 || fila >= laberinto.length) {
            return false;
        }

        if (columna < 0 || columna >= laberinto[0].length) {
            return false;
        }

        if (laberinto[fila][columna] == PARED) {
            return false;
        }

        if (laberinto[fila][columna] == VISITADO) {
            return false;
        }

        return true;
    }

    public static void imprimirLaberinto(int[][] laberinto) {

        for (int i = 0; i < laberinto.length; i++) {

            for (int j = 0; j < laberinto[i].length; j++) {
                System.out.print(laberinto[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("\nLeyenda:");
        System.out.println("0 = pared");
        System.out.println("1 = espacio libre");
        System.out.println("2 = camino recorrido o nodo explorado");
    }

    public static void imprimirTablaResultados() {

        System.out.println("\n\nTABLA DE RESULTADOS");
        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-25s %-15s %-15s %-15s\n", "Tamaño", "Tiempo(ms)", "Llamadas", "Retrocesos");
        System.out.println("---------------------------------------------------------------");

        for (Resultado r : resultados) {
            System.out.printf(
                    "%-25s %-15.4f %-15d %-15d\n",
                    r.tamano,
                    r.tiempo,
                    r.llamadas,
                    r.retrocesos
            );
        }

        System.out.println("---------------------------------------------------------------");
    }

    public static int[][] crearLaberinto5x5() {

        return new int[][]{
                {1, 1, 1, 0, 1},
                {0, 0, 1, 0, 1},
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
    }

    public static int[][] crearLaberinto10x10() {

        return new int[][]{
                {1, 1, 1, 0, 1, 1, 1, 1, 1, 1},
                {0, 0, 1, 0, 1, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 0, 1, 1},
                {1, 0, 0, 0, 0, 0, 1, 0, 1, 0},
                {1, 1, 1, 1, 1, 0, 1, 1, 1, 0},
                {0, 0, 0, 0, 1, 0, 0, 0, 1, 1},
                {1, 1, 1, 0, 1, 1, 1, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };
    }

    public static int[][] crearLaberinto20x20() {

        int[][] laberinto = new int[20][20];

        for (int i = 0; i < 20; i++) {
            Arrays.fill(laberinto[i], 1);
        }

        for (int i = 1; i < 19; i++) {
            laberinto[i][3] = 0;
        }

        for (int i = 0; i < 15; i++) {
            laberinto[5][i] = 0;
        }

        for (int i = 5; i < 20; i++) {
            laberinto[10][i] = 0;
        }

        for (int i = 2; i < 18; i++) {
            laberinto[i][12] = 0;
        }

        for (int i = 6; i < 20; i++) {
            laberinto[15][i] = 0;
        }

        laberinto[4][3] = 1;
        laberinto[5][14] = 1;
        laberinto[10][4] = 1;
        laberinto[10][16] = 1; // paso por la pared de la fila 10: sin esta celda el laberinto no tiene salida
        laberinto[14][12] = 1;
        laberinto[15][5] = 1;

        laberinto[0][0] = 1;
        laberinto[19][19] = 1;

        return laberinto;
    }

    public static int[][] crearLaberintoImposible() {

        return new int[][]{
                {1, 1, 1, 0, 1},
                {0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 0, 1}
        };
    }
}

class Resultado {

    String tamano;
    double tiempo;
    int llamadas;
    int retrocesos;

    public Resultado(String tamano, double tiempo, int llamadas, int retrocesos) {
        this.tamano = tamano;
        this.tiempo = tiempo;
        this.llamadas = llamadas;
        this.retrocesos = retrocesos;
    }
}