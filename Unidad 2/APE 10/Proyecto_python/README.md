# APE 10 en Python

Genera las nueve distribuciones y guarda las tablas y gráficas en `results/`.

## Requisitos

- Python 3.13.x con `venv` y `pip`.
- Windows de 64 bits, Linux moderno de 64 bits o macOS moderno. Hay paquetes para Linux x86_64/ARM64 y macOS Intel/Apple Silicon; su instalación depende también de la versión del sistema.
- Internet para instalar las dependencias fijadas en el `requirements.txt` del APE.
- Una carpeta con permisos de escritura.

Descarga o clona el APE completo: `requirements.txt` está un nivel por encima de `Proyecto_python`. No descargues solo esa subcarpeta. Crea `.venv` en cada equipo: un entorno virtual de Windows no se reutiliza en Linux o macOS.

En los comandos, reemplaza `[tu_ruta]` por la carpeta que contiene `Proyecto_python`. Conserva las comillas si hay espacios en la ruta.

## Windows (PowerShell)

Primera ejecución, con Python 3.13 instalado:

```powershell
cd "[tu_ruta]\Proyecto_python"
python --version
python -m venv .venv
.\.venv\Scripts\python.exe -m pip install --upgrade pip
.\.venv\Scripts\python.exe -m pip install -r ..\requirements.txt
.\.venv\Scripts\python.exe -m vista.main
```

Comprueba que `python --version` muestre 3.13.x. Si tienes varias versiones y el lanzador `py`, puedes crear el entorno con `py -3.13 -m venv .venv`.

No hace falta activar el entorno ni cambiar la política de PowerShell: se utiliza directamente su ejecutable.

Siguientes ejecuciones:

```powershell
cd "[tu_ruta]\Proyecto_python"
.\.venv\Scripts\python.exe -m vista.main
```

Con otros valores:

```powershell
.\.venv\Scripts\python.exe -m vista.main --cantidad 20000 --semilla 2026 --salida "mis resultados"
```

## Linux

Instala Python 3.13 con su módulo `venv`. Desde una terminal:

```bash
cd "[tu_ruta]/Proyecto_python"
python3.13 --version
python3.13 -m venv .venv
./.venv/bin/python -m pip install --upgrade pip
./.venv/bin/python -m pip install -r ../requirements.txt
./.venv/bin/python -m vista.main
```

Si tu comando `python3` ya corresponde a 3.13, puedes usarlo en lugar de `python3.13` para crear el entorno. Si falta `venv` o `ensurepip`, instala el paquete de entorno virtual correspondiente a esa versión de Python mediante el gestor de tu distribución; por ejemplo, `python3.13-venv` en sistemas que proporcionen ese paquete.

Siguientes ejecuciones:

```bash
cd "[tu_ruta]/Proyecto_python"
./.venv/bin/python -m vista.main
```

## macOS

Instala Python 3.13; no des por hecho que el Python incluido en el sistema tiene esa versión. En Terminal:

```bash
cd "[tu_ruta]/Proyecto_python"
python3.13 --version
python3.13 -m venv .venv
./.venv/bin/python -m pip install --upgrade pip
./.venv/bin/python -m pip install -r ../requirements.txt
./.venv/bin/python -m vista.main
```

Si `python3 --version` indica 3.13.x, también puedes usar `python3` para crear el entorno.

Siguientes ejecuciones, con parámetros personalizados (también sirve en Linux):

```bash
cd "[tu_ruta]/Proyecto_python"
./.venv/bin/python -m vista.main --cantidad 20000 --semilla 2026 --salida "mis resultados"
```

## Opciones y resultados

| Opción | Valor inicial | Valores permitidos |
|---|---|---|
| `--cantidad` | `10000` | Entero entre 2 y 1000000, por distribución. |
| `--semilla` | `42` | Entero entre 0 y 4294967295. |
| `--salida` | `results` | Ruta de una carpeta donde se pueda escribir. |

Los comandos deben ejecutarse desde `Proyecto_python`; así se encuentran las carpetas `modelo`, `controlador` y `vista`. La salida predeterminada queda en `Proyecto_python/results/`: `comparacion.csv`, `resumen.txt` y nueve PNG en `graficos/`.

Las imágenes se guardan sin abrir ventanas. No se necesita Jupyter ni un escritorio gráfico. Las versiones de NumPy, SciPy, Pandas y Matplotlib están fijadas en `../requirements.txt`.

Si aparece un error al localizar `requirements.txt`, comprueba que estás en `Proyecto_python` y que conservaste el APE completo. Si cambias de sistema operativo, crea un entorno nuevo e instala las dependencias otra vez.

Las instrucciones cubren estos sistemas con los requisitos indicados. Otros intérpretes, arquitecturas, sistemas antiguos o equipos con restricciones de instalación pueden necesitar ajustes. Consulta el [README general](../README.md) para el modelo matemático y la estructura MVC.
