# Análisis de rendimiento y profiling de estructuras Map

## Limitaciones encontradas con el profiler

Durante el desarrollo del análisis de rendimiento, se intentó utilizar herramientas de profiling como VisualVM para medir el consumo de CPU y tiempo de ejecución de las operaciones sobre distintas implementaciones de `Map` (HashMap, TreeMap y LinkedHashMap). Sin embargo, no fue posible obtener resultados consistentes debido a varios factores técnicos. Además se intento utilizar el de IntelliJ IDEA, pero solo se cuenta con el plan gratuito, por lo que se simulo el profiler mediante mediciones de tiempo. Por estas razones, se optó por utilizar mediciones manuales mediante `System.nanoTime()`, permitiendo obtener resultados empíricos para comparar el rendimiento entre las distintas estructuras de datos.

---

## Comparación de tiempos de ejecución

A continuación se presentan los resultados obtenidos al ejecutar 5 pruebas para cada implementación de `Map`, en busca de resultados más significativos:

| Test # | HashMap (ns) | TreeMap (ns) | LinkedHashMap (ns) |
|--------|-------------|-------------|--------------------|
|    1   |   1052700   |  16705100   |      2214300       |
|    2   |   1027200   |  14887400   |      1963600       |
|    3   |   1867900   |  17322200   |      4493900       |
|    4   |   960300    |  16024500   |      1963900       |
|    5   |   1247000   |  14923200   |      4084800       |

---

## Observaciones

- **HashMap** tiene el mejor rendimiento en operaciones de acceso (`O(1)` promedio) (teórico).
- **TreeMap** presenta mayor costo debido a su estructura basada en árboles (`O(log n)`) (teórico).
- **LinkedHashMap** mantiene orden de inserción con rendimiento similar a HashMap (`O(1)` promedio) (teórico), aunque con un poco más de gasto constante de recursos que HashMap.