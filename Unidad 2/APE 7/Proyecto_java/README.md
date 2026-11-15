# APE 7 · Java

Estima π con el método de Monte Carlo. Usa JDK 21 y la biblioteca estándar de Java.

## Compilación y uso

Los comandos son los mismos en Windows, Linux y macOS. Ejecútalos desde la carpeta `APE 7`.

```sh
cd Proyecto_java
javac -encoding UTF-8 -d bin vista/Main.java
java -cp bin vista.Main
```

La semilla predeterminada es `12345`. Añade `--semilla 42` al comando de ejecución para cambiarla. Usa `--salida` para elegir otra carpeta y `--help` para ver las opciones.

En `resultados_java/` se guardan `resultados_java.csv` y `convergencia_java.svg`. Abre el SVG en el navegador para ver la gráfica.

## Estructura

- `modelo/` contiene el generador y la simulación.
- `controlador/` coordina el cálculo y la exportación.
- `vista/` contiene `Main.java` y genera el CSV y la gráfica.
