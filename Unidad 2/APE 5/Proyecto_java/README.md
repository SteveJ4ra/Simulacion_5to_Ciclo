# APE 5 en Java

Genera 10 000 valores por semilla, compara dos semillas y muestra las primeras 20 observaciones y el período teórico. Java y Python implementan el mismo generador.

## Requisitos

- JDK 11 o superior. Deben funcionar `java` y `javac` desde la terminal, usando la misma instalación.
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
$archivos = Get-ChildItem -Path Main.java, modelo, controlador, vista -Filter *.java -File -Recurse
javac -encoding UTF-8 -d bin $archivos.FullName
java "-Djava.awt.headless=true" -cp "bin" Main --exportar resultados_java
```

Espera a que la compilación termine sin errores antes de ejecutar la última línea. Para volver a ejecutar sin cambios en el código:

```powershell
java "-Djava.awt.headless=true" -cp "bin" Main --exportar resultados_java
```

## Linux

Instala JDK 11 o superior con el gestor de paquetes de tu distribución.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
javac -encoding UTF-8 -d bin Main.java modelo/*.java controlador/*.java vista/*.java
java -Djava.awt.headless=true -cp "bin" Main --exportar resultados_java
```

Para volver a ejecutar, desde `Proyecto_java`:

```bash
java -Djava.awt.headless=true -cp "bin" Main --exportar resultados_java
```

## macOS

Instala JDK 11 o superior y abre Terminal.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
javac -encoding UTF-8 -d bin Main.java modelo/*.java controlador/*.java vista/*.java
java -Djava.awt.headless=true -cp "bin" Main --exportar resultados_java
```

Para volver a ejecutar, desde `Proyecto_java`:

```bash
java -Djava.awt.headless=true -cp "bin" Main --exportar resultados_java
```

## Opciones y resultados

Las semillas iniciales son 12345 y 54321. La cantidad inicial es 10000. Puedes usar `--semilla`, `--comparar-semilla` y `--cantidad`. Sin `--exportar`, solo se muestra la consola. Si ya existen los archivos exportados, elige otra subcarpeta, como `resultados_python/prueba2` o `resultados_java/prueba2`.

La semilla debe ser un entero entre 0 y 4294967295. Añade las opciones al final del comando de ejecución, después de `Main`. Recompila si cambias el código fuente.

Los comandos anteriores guardan un CSV con ambas secuencias y dos gráficas SVG en `resultados_java/`, dentro de `Proyecto_java`. Abre los PNG con un visor de imágenes y los SVG con el navegador. No se necesita una ventana gráfica para ejecutar el cálculo.

## Carpetas del código

- `modelo/`: generador y cálculos.
- `controlador/`: coordinación.
- `vista/`: consola, gráficas o exportación.

`bin/` contiene los archivos compilados y queda excluida de Git. Si `javac` no se reconoce, instala un JDK y revisa PATH: un JRE por sí solo no incluye el compilador. Si aparece `ClassNotFoundException`, verifica que la compilación terminó bien y que ejecutas desde `Proyecto_java`. En Linux, si faltan fuentes en una instalación mínima, instala las fuentes del sistema y Fontconfig.
