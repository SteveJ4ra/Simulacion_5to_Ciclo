# APE 8 en Java

Genera muestras uniformes y exponenciales por transformada inversa. Compara estadísticas y crea histogramas con curvas teóricas usando Java2D.

Requiere JDK 21 o superior. No necesita librerías externas. Ejecuta los comandos desde esta carpeta.

## Windows (PowerShell)

```powershell
javac -encoding UTF-8 -d bin vista/Main.java
java -cp bin vista.Main
```

## Linux y macOS

```bash
javac -encoding UTF-8 -d bin vista/Main.java
java -cp bin vista.Main
```

## Uso

Por defecto genera 10 000 datos por muestra con semilla 12345 y tasas 0.5, 1 y 2.

```bash
java -cp bin vista.Main --cantidad 20000 --semilla 2026
```

La cantidad admite entre 2 y 1 000 000 datos y la semilla entre 0 y 4294967295. El máximo de datos es un límite práctico de esta aplicación. Usa `--salida otra_carpeta` para elegir el destino.

## Estructura

- `modelo/GeneradorLCG.java`: números uniformes.
- `modelo/Distribuciones.java`: transformada inversa y densidad.
- `modelo/Estadistica.java`: medias, varianzas y errores porcentuales.
- `modelo/Experimento.java`: creación de las muestras.
- `controlador/Controlador.java`: coordinación.
- `vista/Main.java`: argumentos y consola.
- `vista/Exportacion.java`: CSV y parámetros.
- `vista/Grafica.java`: histogramas y curvas en PNG.

## Resultados

En `resultados_java` se guardan `muestras.csv`, `estadisticas.csv`, `parametros.txt`, `uniforme.png`, tres imágenes `exponencial_<tasa>.png` y `comparacion_tasas.png`. Se guardan sin abrir ventanas; puedes abrir las imágenes al terminar.
