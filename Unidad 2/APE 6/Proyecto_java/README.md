# APE 6 en Java

Genera una secuencia de 10 000 valores y aplica Chi-cuadrado y Kolmogorov-Smirnov para contrastar su ajuste a la distribución uniforme.

## Requisitos

- JDK 21 o superior. Deben funcionar `java` y `javac` desde la terminal, usando la misma instalación.
- Windows: PowerShell. Linux y macOS: una terminal con Bash o Zsh.
- Necesita Apache Commons Math 3.6.1. Los pasos de abajo la descargan en `lib/` si falta. La librería también se incluye en este proyecto.
- Una carpeta donde se pueda escribir para guardar compilados y resultados.

No se necesita un IDE ni Maven. Reemplaza `[tu_ruta]` por la carpeta que contiene `Proyecto_java` y conserva las comillas si hay espacios en la ubicación.

## Windows (PowerShell)

Compila y ejecuta desde esta carpeta:

```powershell
cd "[tu_ruta]\Proyecto_java"
java -version
javac -version
New-Item -ItemType Directory -Force lib | Out-Null
if (-not (Test-Path "lib/commons-math3-3.6.1.jar")) {
    Invoke-WebRequest -UseBasicParsing -Uri "https://repo.maven.apache.org/maven2/org/apache/commons/commons-math3/3.6.1/commons-math3-3.6.1.jar" -OutFile "lib/commons-math3-3.6.1.jar"
}
$archivos = Get-ChildItem -Path Main.java, modelo, controlador, vista -Filter *.java -File -Recurse
javac -encoding UTF-8 -cp "lib/commons-math3-3.6.1.jar" -d bin $archivos.FullName
java "-Djava.awt.headless=true" -cp "bin;lib/commons-math3-3.6.1.jar" Main
```

Espera a que la compilación termine sin errores antes de ejecutar la última línea. Para volver a ejecutar sin cambios en el código:

```powershell
java "-Djava.awt.headless=true" -cp "bin;lib/commons-math3-3.6.1.jar" Main
```

## Linux

Instala JDK 21 o superior con el gestor de paquetes de tu distribución. También necesitas curl e Internet si falta la librería.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
mkdir -p lib
if [ ! -f lib/commons-math3-3.6.1.jar ]; then
    curl -fL "https://repo.maven.apache.org/maven2/org/apache/commons/commons-math3/3.6.1/commons-math3-3.6.1.jar" -o lib/commons-math3-3.6.1.jar
fi
javac -encoding UTF-8 -cp "lib/commons-math3-3.6.1.jar" -d bin Main.java modelo/*.java controlador/*.java vista/*.java
java -Djava.awt.headless=true -cp "bin:lib/commons-math3-3.6.1.jar" Main
```

Para volver a ejecutar, desde `Proyecto_java`:

```bash
java -Djava.awt.headless=true -cp "bin:lib/commons-math3-3.6.1.jar" Main
```

## macOS

Instala JDK 21 o superior y abre Terminal. Se usa curl para descargar la librería solo si falta.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
mkdir -p lib
if [ ! -f lib/commons-math3-3.6.1.jar ]; then
    curl -fL "https://repo.maven.apache.org/maven2/org/apache/commons/commons-math3/3.6.1/commons-math3-3.6.1.jar" -o lib/commons-math3-3.6.1.jar
fi
javac -encoding UTF-8 -cp "lib/commons-math3-3.6.1.jar" -d bin Main.java modelo/*.java controlador/*.java vista/*.java
java -Djava.awt.headless=true -cp "bin:lib/commons-math3-3.6.1.jar" Main
```

Para volver a ejecutar, desde `Proyecto_java`:

```bash
java -Djava.awt.headless=true -cp "bin:lib/commons-math3-3.6.1.jar" Main
```

## Opciones y resultados

La semilla inicial es 12345 y la cantidad es 10000. Puedes ajustar `--semilla`, `--a`, `--c`, `--m`, `--cantidad` y `--salida`. Usa `--help` para ver las opciones. La cantidad admite entre 50 y 1000000. Cada nueva ejecución reemplaza los resultados del mismo nombre.

La semilla debe ser un entero entre 0 y 4294967295. Añade las opciones al final del comando de ejecución, después de `Main`. Recompila si cambias el código fuente.

Los comandos anteriores guardan tres CSV: secuencia, frecuencias y pruebas; además, una gráfica SVG en `resultados_java/`, dentro de `Proyecto_java`. Abre el SVG con el navegador. No se necesita una ventana gráfica para ejecutar el cálculo.

## Carpetas del código

- `modelo/`: generador y cálculos.
- `controlador/`: coordinación.
- `vista/`: consola, gráficas o exportación.

`bin/` contiene los archivos compilados y queda excluida de Git. Si `javac` no se reconoce, instala un JDK y revisa PATH: un JRE por sí solo no incluye el compilador. Si aparece `ClassNotFoundException`, verifica que la compilación terminó bien y que ejecutas desde `Proyecto_java`. En Linux, si faltan fuentes en una instalación mínima, instala las fuentes del sistema y Fontconfig.
