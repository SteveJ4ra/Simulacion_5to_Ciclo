# APE 9 en Java

Genera candidatos para f(x)=2x y para la actividad complementaria f(x)=3x². Ejecuta 1000, 5000 y 10000 candidatos por modelo y compara sus eficiencias con la teoría.

## Requisitos

- JDK 21 o superior. Deben funcionar `java` y `javac` desde la terminal, usando la misma instalación.
- Windows: PowerShell. Linux y macOS: una terminal con Bash o Zsh.
- Utiliza únicamente la biblioteca estándar de Java.
- Una carpeta donde se pueda escribir para guardar compilados y resultados.

No se necesita un IDE ni Maven. Reemplaza `[tu_ruta]` por la carpeta que contiene `Proyecto_java` y conserva las comillas si hay espacios en la ubicación.

## Windows (PowerShell)

Compila y ejecuta desde esta carpeta:

```powershell
cd "[tu_ruta]\Proyecto_java"
java -version
javac -version
$archivos = Get-ChildItem -Path modelo, controlador, vista -Filter *.java -File -Recurse
javac -encoding UTF-8 -d bin $archivos.FullName
java "-Djava.awt.headless=true" -cp "bin" vista.Main
```

Espera a que la compilación termine sin errores antes de ejecutar la última línea. Para volver a ejecutar sin cambios en el código:

```powershell
java "-Djava.awt.headless=true" -cp "bin" vista.Main
```

## Linux

Instala JDK 21 o superior con el gestor de paquetes de tu distribución.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
javac -encoding UTF-8 -d bin modelo/*.java controlador/*.java vista/*.java
java -Djava.awt.headless=true -cp "bin" vista.Main
```

Para volver a ejecutar, desde `Proyecto_java`:

```bash
java -Djava.awt.headless=true -cp "bin" vista.Main
```

## macOS

Instala JDK 21 o superior y abre Terminal.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
javac -encoding UTF-8 -d bin modelo/*.java controlador/*.java vista/*.java
java -Djava.awt.headless=true -cp "bin" vista.Main
```

Para volver a ejecutar, desde `Proyecto_java`:

```bash
java -Djava.awt.headless=true -cp "bin" vista.Main
```

## Opciones y resultados

La semilla inicial es 12345. Puedes cambiarla con `--semilla` y elegir destino con `--salida`. Se ejecutan automáticamente seis escenarios: dos modelos con 1000, 5000 y 10000 candidatos. N cuenta candidatos, no aceptados. Cada nueva ejecución reemplaza los resultados del mismo nombre.

La semilla debe ser un entero entre 0 y 4294967295. Añade las opciones al final del comando de ejecución, después de `vista.Main`. Recompila si cambias el código fuente.

Los comandos anteriores guardan resumen.csv, parametros.txt y un CSV y PNG por escenario con los puntos aceptados/rechazados y el histograma junto a la curva teórica en `resultados_java/`, dentro de `Proyecto_java`. Abre los PNG con un visor de imágenes. No se necesita una ventana gráfica para ejecutar el cálculo.

## Carpetas del código

- `modelo/`: generador y cálculos.
- `controlador/`: coordinación.
- `vista/`: consola, gráficas o exportación.

`bin/` contiene los archivos compilados y queda excluida de Git. Si `javac` no se reconoce, instala un JDK y revisa PATH: un JRE por sí solo no incluye el compilador. Si aparece `ClassNotFoundException`, verifica que la compilación terminó bien y que ejecutas desde `Proyecto_java`. En Linux, si faltan fuentes en una instalación mínima, instala las fuentes del sistema y Fontconfig.
