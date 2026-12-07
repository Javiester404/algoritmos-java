# Laboratorio: Las Olimpiadas de la Ordenacion

## 1. Introduccion

En este laboratorio se implementaron y compararon tres algoritmos de ordenacion: Bubble Sort, Merge Sort y Quick Sort. La finalidad fue medir su eficiencia usando `System.nanoTime()`, ejecutar cada prueba 10 veces y relacionar los resultados con la complejidad Big O. Tambien se incorporo una metrica de altura recursiva `h` para observar el comportamiento de los algoritmos recursivos.

## 2. Objetivos

**Objetivo tecnico:** implementar, medir y comparar Bubble Sort, Merge Sort y Quick Sort mediante tiempos promedio de ejecucion.

**Objetivo etico y sostenible:** estimar el impacto ambiental de la seleccion de algoritmos, calculando el posible ahorro de CO2 al usar un algoritmo eficiente en lugar de uno cuadratico.

## 3. Fundamento teorico

Bubble Sort compara elementos vecinos e intercambia posiciones cuando estan desordenados. Su mejor caso puede ser O(n) si el arreglo ya esta ordenado, pero su caso promedio y peor caso son O(n^2).

Merge Sort utiliza la estrategia divide y venceras. Divide el arreglo en mitades, ordena cada mitad y luego fusiona los resultados. Su complejidad es O(n log n) en el mejor, promedio y peor caso.

Quick Sort tambien usa divide y venceras. Cuando el pivote genera particiones equilibradas, su rendimiento promedio es O(n log n). Sin embargo, si se elige el primer elemento como pivote y el arreglo ya esta ordenado, el arbol de recursion se vuelve unilateral, la altura h tiende a n y el rendimiento se degrada a O(n^2).

## 4. Metodologia

Se implemento un programa en Java llamado `OlimpiadasOrdenacion.java`. El programa realiza lo siguiente:

1. Genera arreglos de tamanos 10.000, 100.000 y 1.000.000.
2. Prueba tres estados de datos: aleatorio, ordenado e inverso.
3. Ejecuta cada algoritmo 10 veces y calcula la media aritmetica.
4. Registra la altura recursiva `h` en Merge Sort y Quick Sort.
5. Calcula el ahorro estimado de CO2 al comparar Bubble Sort con Quick Sort Random.

## 5. Resultados obtenidos en una ejecucion de prueba

> Los tiempos pueden cambiar dependiendo del computador donde se ejecute el programa.

```text
LABORATORIO: OLIMPIADAS DE LA ORDENACION
Repeticiones por prueba: 10
Medicion: System.nanoTime()

ESTADO DE DATOS: ALEATORIO
n=10000  Bubble Sort: 198.52 ms, h=N/A
n=10000  Merge Sort: 4.57 ms, h=15
n=10000  Quick Sort Random: 4.39 ms, h=36
n=10000  Quick Sort Primer Pivote: 1.16 ms, h=31
Ahorro estimado: 6309.0727 kg CO2/anio

n=100000 Merge Sort: 19.62 ms, h=18
n=100000 Quick Sort Random: 14.29 ms, h=43
n=100000 Quick Sort Primer Pivote: omitido, h tiende a n

n=1000000 Merge Sort: 335.82 ms, h=21
n=1000000 Quick Sort Random: 230.43 ms, h=53
n=1000000 Quick Sort Primer Pivote: omitido, h tiende a n

ESTADO DE DATOS: ORDENADO
n=10000  Bubble Sort: 0.0084 ms, h=N/A
n=10000  Merge Sort: 0.7074 ms, h=15
n=10000  Quick Sort Random: 0.6007 ms, h=31
n=10000  Quick Sort Primer Pivote: 100.64 ms, h=9999

ESTADO DE DATOS: INVERSO
n=10000  Bubble Sort: 125.82 ms, h=N/A
n=10000  Merge Sort: 0.6758 ms, h=15
n=10000  Quick Sort Random: 0.7171 ms, h=32
n=10000  Quick Sort Primer Pivote: 100.37 ms, h=9999
Ahorro estimado: 4065.8985 kg CO2/anio
```

## 6. Analisis de altura recursiva

En Merge Sort, la altura se mantiene cercana a log2(n), porque el arreglo se divide en partes balanceadas. Por ejemplo, para n=10.000, la altura fue 15, valor cercano a log2(10000).

En Quick Sort Random, la altura no siempre es exactamente log2(n), pero normalmente se mantiene controlada porque el pivote aleatorio evita particiones totalmente desequilibradas.

En Quick Sort con primer pivote, cuando el arreglo esta ordenado o inverso, la altura fue 9999 para n=10.000. Esto demuestra que la recursion se comporta como una lista, es decir, h tiende a n.

## 7. Calculo ambiental

La guia plantea una CPU de 65 W, equivalente a 0.065 kW, y un factor de emision de 0.5 g de CO2 por cada kJ. Con esos datos, el programa usa la siguiente formula:

```text
ahorroSegundos = tiempoBubble - tiempoQuick
energiaKJ = 0.065 * ahorroSegundos * 1.000.000.000
CO2_kg = (energiaKJ * 0.5) / 1000
```

Para n=10.000 con datos aleatorios, el ahorro estimado fue aproximadamente 6309.0727 kg de CO2 al anio al migrar de Bubble Sort a Quick Sort Random, considerando 10^9 ordenaciones.

## 8. Reflexion etica

No es etico ignorar la complejidad algoritmica cuando un sistema procesa grandes volumenes de datos. Aunque en un ejercicio pequeno la diferencia parece minima, en servidores o centros de datos el tiempo de CPU se multiplica por millones o miles de millones de operaciones. Por eso, elegir algoritmos eficientes como Merge Sort o Quick Sort optimizado reduce consumo de energia, costos operativos y emisiones de CO2.

## 9. Conclusiones

Bubble Sort es facil de implementar, pero no es recomendable para grandes cantidades de datos porque su complejidad promedio y peor caso es O(n^2).

Merge Sort es estable y mantiene rendimiento O(n log n), aunque requiere memoria adicional.

Quick Sort Random fue uno de los algoritmos mas eficientes, porque el pivote aleatorio ayuda a mantener el arbol de recursion relativamente equilibrado.

Quick Sort con primer pivote evidencia la degeneracion del arbol recursivo cuando los datos estan ordenados o en orden inverso, porque la altura h se aproxima a n.

La seleccion de algoritmos eficientes tambien tiene impacto ambiental, ya que reduce el tiempo de CPU y, por tanto, el consumo energetico.

## 10. Referencias

- Aguas, L., & Joyanes, L. (2021). Estructuras de Datos y Algoritmos en Java.
- Joyanes Aguilar, L. Fundamentos de Programacion. McGraw-Hill.
- Universidad Carlos III de Madrid. Materiales de Estructura de Datos y Algoritmos.
