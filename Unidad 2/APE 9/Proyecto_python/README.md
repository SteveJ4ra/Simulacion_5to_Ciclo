# APE 9 en Python

Genera candidatos para f(x)=2x y para la actividad complementaria f(x)=3x². Ejecuta 1000, 5000 y 10000 candidatos por modelo y compara sus eficiencias con la teoría.

## Requisitos

- Python 3.13 con los módulos `venv` y `pip`.
- NumPy y Matplotlib.
- Internet para instalar dependencias si el archivo de requisitos las contiene.
- La carpeta completa del APE: `requirements.txt` debe quedar un nivel por encima de `Proyecto_python`.

En cada ruta, reemplaza `[tu_ruta]` por la carpeta que contiene `Proyecto_python`. Por ejemplo, una ubicación posible sería la carpeta `APE 9` que descargaste. Mantén las comillas si hay espacios.

## Windows (PowerShell)

Primera instalación y ejecución:

```powershell
cd "[tu_ruta]\Proyecto_python"
python --version
python -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r ..\requirements.txt
.\.venv\Scripts\python.exe -m vista.main
```

Comprueba que el comando `python` corresponda a Python 3.13. Si tienes varias versiones y el lanzador `py`, puedes crear el entorno con `py -3.13 -m venv .venv`.

Para volver a ejecutar, desde `Proyecto_python`:

```powershell
.\.venv\Scripts\python.exe -m vista.main
```

No hace falta activar el entorno ni cambiar la política de PowerShell: los comandos usan directamente su intérprete.

## Linux

Instala Python 3.13 y el paquete `venv` correspondiente a esa versión. Primera ejecución:

```bash
cd "[tu_ruta]/Proyecto_python"
python3.13 --version
python3.13 -m venv .venv
./.venv/bin/python -m pip install -r ../requirements.txt
./.venv/bin/python -m vista.main
```

Para volver a ejecutar, desde `Proyecto_python`:

```bash
./.venv/bin/python -m vista.main
```

Si `python3 --version` ya indica 3.13, puedes usar `python3` en lugar de `python3.13` para crear el entorno. Si falta `venv` o `ensurepip`, instala el módulo para esa versión mediante el gestor de paquetes de tu distribución.

## macOS

Instala Python 3.13. No des por hecho que el Python del sistema tiene esa versión. En Terminal:

```bash
cd "[tu_ruta]/Proyecto_python"
python3.13 --version
python3.13 -m venv .venv
./.venv/bin/python -m pip install -r ../requirements.txt
./.venv/bin/python -m vista.main
```

Para volver a ejecutar, desde `Proyecto_python`:

```bash
./.venv/bin/python -m vista.main
```

Si tu comando `python3` corresponde a 3.13, puedes usarlo para crear el entorno.

## Opciones y resultados

La semilla inicial es 12345. Puedes cambiarla con `--semilla` y elegir destino con `--salida`. Se ejecutan automáticamente seis escenarios: dos modelos con 1000, 5000 y 10000 candidatos. N cuenta candidatos, no aceptados. Cada nueva ejecución reemplaza los resultados del mismo nombre.

La semilla debe ser un entero entre 0 y 4294967295. Las opciones se añaden al comando de ejecución, después de `-m vista.main`.

Los comandos anteriores guardan resumen.csv, parametros.txt y un CSV y PNG por escenario con los puntos aceptados/rechazados y el histograma junto a la curva teórica en `resultados_python/`, dentro de `Proyecto_python`. Abre las imágenes desde el explorador de archivos; no se abre una ventana automáticamente.

## Carpetas del código

- `modelo/`: generación de datos y resultados del modelo.
- `controlador/`: coordinación del experimento.
- `vista/`: presentación, gráficas o exportación.

Ejecuta siempre desde `Proyecto_python` para que se encuentren los módulos. Si aparece un error al localizar `requirements.txt`, comprueba que conservaste la estructura completa del APE. Crea un entorno nuevo en cada equipo: no copies `.venv` entre sistemas operativos.

Las dependencias están fijadas para facilitar la instalación en equipos de escritorio modernos. Si tu sistema o arquitectura no tiene paquetes compatibles, necesitarás una instalación de Python compatible con esas versiones.
