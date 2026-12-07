# Algoritmos en Java

Tres laboratorios de algoritmos en **Java**, de la materia de Programación. No se quedan en implementar el algoritmo: cada uno **mide** su comportamiento (pasos, tiempo con `System.nanoTime()`, altura de la recursión, llamadas recursivas, retrocesos) y compara los resultados con la teoría (notación Big O).

| Laboratorio | Carpeta | Qué compara |
|---|---|---|
| **Búsqueda lineal vs. binaria** | [`busqueda/`](busqueda/BusquedaLinealBinaria.java) | Cantidad de pasos según el tamaño del arreglo: O(n) contra O(log n). |
| **Olimpiadas de la ordenación** | [`ordenamiento/`](ordenamiento/OlimpiadasOrdenacion.java) | Bubble Sort, Merge Sort y dos versiones de Quick Sort con datos aleatorios, ordenados e inversos, hasta 1.000.000 de elementos. Incluye [informe](ordenamiento/INFORME.md). |
| **Laberintos con backtracking** | [`backtracking/`](backtracking/LaberintoBacktracking.java) | Búsqueda de la salida de laberintos de 5x5, 10x10 y 20x20, y cómo influye el orden de exploración. |

Las salidas completas de una ejecución están en [`resultados/`](resultados/).

---

## 1. Búsqueda lineal vs. binaria

El programa genera un arreglo aleatorio del tamaño indicado, busca un número con **búsqueda lineal**, ordena el arreglo y lo busca con **búsqueda binaria** (iterativa). Después arma una tabla de pasos en el peor caso (número que no existe) para distintos tamaños:

| Tamaño | Pasos lineal | Pasos binaria |
|---|---|---|
| 10 | 10 | 3 |
| 100 | 100 | 6 |
| 1.000 | 1.000 | 9 |
| 10.000 | 10.000 | 13 |
| 100.000 | 100.000 | 16 |

Con 100.000 elementos, la búsqueda lineal necesita 100.000 comparaciones y la binaria solo 16 (≈ log₂ n).

## 2. Olimpiadas de la ordenación

Compara cuatro algoritmos implementados a mano. Cada prueba se repite **10 veces** y se informa el promedio. Al terminar, se verifica que el arreglo quedó ordenado.

- **Bubble Sort** optimizado: se detiene si en una pasada no hubo intercambios.
- **Merge Sort** recursivo, con arreglo auxiliar.
- **Quick Sort con pivote aleatorio**.
- **Quick Sort con el primer elemento como pivote**: sirve para mostrar el peor caso.

Además de tiempos, registra la **altura máxima de la recursión (h)** y estima el **ahorro de CO₂** al reemplazar Bubble Sort por Quick Sort (CPU de 65 W, 10⁹ ordenaciones al año).

Resultados de una ejecución (JDK 17; los tiempos cambian según el equipo):

**Datos aleatorios**

| n | Bubble | Merge | Quick (aleatorio) | Quick (primer pivote) |
|---|---|---|---|---|
| 10.000 | 135,39 ms | 3,70 ms (h=15) | 3,84 ms (h=36) | 1,03 ms (h=31) |
| 100.000 | omitido* | 12,97 ms (h=18) | 10,09 ms (h=43) | omitido* |
| 1.000.000 | omitido* | 147,33 ms (h=21) | 116,15 ms (h=53) | omitido* |

**Datos ya ordenados (n = 10.000)**

| Bubble | Merge | Quick (aleatorio) | Quick (primer pivote) |
|---|---|---|---|
| 0,0041 ms | 0,43 ms (h=15) | 0,38 ms (h=31) | 40,82 ms (**h=9.999**) |

\* Se omiten a propósito para no congelar el equipo: Bubble Sort es O(n²), y Quick Sort con primer pivote sobre datos ordenados produce una recursión de altura ≈ n que desborda la pila. Bubble Sort se puede forzar con `java OlimpiadasOrdenacion full`.

**Conclusiones**
- Merge Sort mantiene h ≈ log₂ n en todos los casos (15 para n=10.000, 21 para n=1.000.000).
- Con datos ordenados, Quick Sort con primer pivote **degenera**: h = 9.999 para n = 10.000, es decir, O(n²). El pivote aleatorio lo evita.
- Bubble Sort gana **solo** con datos ya ordenados, porque termina en una pasada (O(n)). Por eso el ahorro de CO₂ da negativo en ese caso: ahí no conviene cambiarlo.
- Con datos aleatorios y n = 10.000, pasar de Bubble Sort a Quick Sort ahorra unos 4.275 kg de CO₂ al año en el escenario planteado.

El análisis completo, con la parte ética y ambiental, está en el [informe](ordenamiento/INFORME.md).

## 3. Laberintos con backtracking

Busca un camino desde la esquina superior izquierda hasta la inferior derecha. Avanza en cuatro direcciones, marca las celdas visitadas y **retrocede** cuando llega a un callejón sin salida. Cuenta llamadas recursivas, retrocesos y profundidad máxima.

| Prueba | ¿Encontró salida? | Llamadas | Retrocesos | Profundidad máx. |
|---|---|---|---|---|
| 5x5 | Sí | 29 | 2 | 9 |
| 10x10 | Sí | 60 | 0 | 24 |
| 20x20 | Sí | 782 | 116 | 137 |
| 5x5 – orden ↑ → ↓ ← | Sí | 29 | 2 | 9 |
| 5x5 – orden → ↓ ↑ ← | Sí | **13** | **0** | 8 |
| Laberinto sin solución | No | 45 | 11 | 11 |

- **Orden de exploración:** en el mismo laberinto de 5x5, empezar por la derecha y hacia abajo (hacia donde está la salida) baja de 29 a 13 llamadas y elimina los retrocesos.
- **Laberinto imposible:** el algoritmo recorre todas las celdas alcanzables antes de concluir que no hay salida.
- **El 20x20 es el caso más exigente:** el camino baja por la derecha, cruza la pared de la fila 10 por la abertura `[10][16]`, vuelve a la izquierda por `[14][12]` y llega a la meta por abajo. Antes, el algoritmo entra en varios callejones sin salida: 782 llamadas, 116 retrocesos y una recursión de 137 niveles de profundidad.

---

## Cómo ejecutarlo

**Requisitos:** JDK 11 o superior. Cada laboratorio es un programa independiente:

```bash
cd busqueda
javac BusquedaLinealBinaria.java
java BusquedaLinealBinaria          # pide el tamaño del arreglo y el número a buscar
```

```bash
cd ordenamiento
javac OlimpiadasOrdenacion.java
java OlimpiadasOrdenacion           # agregar "full" para ejecutar Bubble Sort en todos los tamaños
```

```bash
cd backtracking
javac LaberintoBacktracking.java
java LaberintoBacktracking
```

## Estructura

```
algoritmos-java/
├── busqueda/BusquedaLinealBinaria.java
├── ordenamiento/OlimpiadasOrdenacion.java
├── ordenamiento/INFORME.md
├── backtracking/LaberintoBacktracking.java
└── resultados/            # salidas de una ejecución de cada programa
```

## Posibles mejoras

- Marcar con un valor distinto las celdas del camino final y las celdas solo exploradas en el laberinto (hoy ambas se imprimen como `2`).
- Quick Sort iterativo o con recursión por el lado más corto, para no desbordar la pila con datos ordenados.
- Pruebas unitarias con JUnit para cada algoritmo.

## Tecnologías

Java · Recursión · Divide y vencerás · Backtracking · Análisis de complejidad (Big O)
