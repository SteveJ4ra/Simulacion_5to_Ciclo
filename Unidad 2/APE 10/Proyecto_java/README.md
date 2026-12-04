# APE 10 en Java

Genera las nueve distribuciones y guarda las tablas y gráficas en `results/`.

## Requisitos

- JDK 17 o superior: deben funcionar tanto `java` como `javac` en la terminal. Usa ambos de la misma instalación.
- Windows: PowerShell 5.1 o superior. Linux y macOS: Bash y `curl`.
- Internet para descargar las dos dependencias en la primera ejecución.
- Una carpeta con permisos de escritura. Conserva todo `Proyecto_java`, incluido `src/`.

Maven es opcional. Los scripts descargan Apache Commons Math 3.6.1 y XChart 3.8.8 y compilan el proyecto automáticamente. No se necesita un IDE.

En las rutas siguientes, reemplaza `[tu_ruta]` por la carpeta donde guardaste `Proyecto_java`. Mantén las comillas si la ruta contiene espacios. Por ejemplo, si está en `/home/ana/mis trabajos/Proyecto_java`, usa esa ruta completa.

## Windows (PowerShell)

```powershell
cd "[tu_ruta]\Proyecto_java"
java -version
javac -version
powershell -NoProfile -ExecutionPolicy Bypass -File .\ejecutar.ps1
```

La opción `-ExecutionPolicy Bypass` se aplica solo al proceso iniciado; no cambia la política permanente del equipo. Si el equipo tiene una política institucional que lo impide, usa la alternativa con Maven o consulta al administrador.

Para otras ejecuciones, desde esa misma carpeta:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\ejecutar.ps1
```

Con cantidad, semilla y destino personalizados:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\ejecutar.ps1 --cantidad 20000 --semilla 2026 --salida "mis resultados"
```

## Linux

Instala un JDK 17 o superior y `curl` mediante el gestor de paquetes de tu distribución. Después:

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
curl --version
bash ejecutar.sh
```

Para otras ejecuciones:

```bash
cd "[tu_ruta]/Proyecto_java"
bash ejecutar.sh --cantidad 20000 --semilla 2026 --salida "mis resultados"
```

No se necesita `chmod +x`, porque se invoca el archivo con Bash. En instalaciones mínimas de Linux, si Java informa que faltan fuentes, instala las fuentes del sistema y Fontconfig; en Ubuntu/Debian son `fonts-dejavu-core` y `fontconfig`.

## macOS

Instala un JDK 17 o superior. Usa Terminal; no es necesario instalar PowerShell.

```bash
cd "[tu_ruta]/Proyecto_java"
java -version
javac -version
curl --version
bash ejecutar.sh
```

Los parámetros son iguales a los de Linux:

```bash
bash ejecutar.sh --cantidad 20000 --semilla 2026 --salida "mis resultados"
```

## Alternativa con Maven (los tres sistemas)

Si ya tienes Maven 3.8 o superior, desde `Proyecto_java`:

```text
mvn -version
mvn clean compile exec:java
```

Con opciones:

```text
mvn compile exec:java "-Dexec.args=--cantidad 20000 --semilla 2026"
```

## Opciones y resultados

| Opción | Valor inicial | Valores permitidos |
|---|---|---|
| `--cantidad` | `10000` | Entero entre 2 y 1000000, por distribución. |
| `--semilla` | `42` | Entero entre 0 y 4294967295. |
| `--salida` | `results` | Ruta de una carpeta donde se pueda escribir. |

Los scripts guardan `results/` dentro de `Proyecto_java`. Con Maven, las rutas relativas parten de la carpeta desde donde ejecutas el comando; por eso debes entrar primero en `Proyecto_java`.

Se generan `comparacion.csv`, `resumen.txt` y nueve PNG en `graficos/`. No se abre una ventana: abre los PNG desde el explorador de archivos. Java funciona sin escritorio gráfico mediante el modo headless.

Las dependencias se reutilizan desde `lib/`, y las clases se recompilan en `bin/`. Las descargas incompletas no se guardan con el nombre definitivo del JAR. Si había un JAR dañado de una ejecución antigua, borra ese archivo de `lib/` para que el script vuelva a descargarlo.

Si `java` o `javac` no se reconoce, instala/configura el JDK y vuelve a abrir la terminal. Tener solo un JRE no permite compilar.

El ejecutable es `edu.unl.simulacion.vista.Main`. Las carpetas MVC están en `src/main/java/edu/unl/simulacion/`. Consulta los parámetros matemáticos en el [README general](../README.md).
