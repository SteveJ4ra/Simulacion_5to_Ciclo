# APE 7 · Python

Estima π con el método de Monte Carlo. Usa Python 3.10 o posterior y Matplotlib. La versión de Matplotlib está fijada en [requirements.txt](../requirements.txt).

## Instalación y uso

Ejecuta los comandos desde la carpeta `APE 7`.

**Windows (PowerShell)**

```powershell
cd Proyecto_python
python -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r ..\requirements.txt
.\.venv\Scripts\python.exe -m vista.main
```

**Linux y macOS**

```bash
cd Proyecto_python
python3 -m venv .venv
./.venv/bin/python -m pip install -r ../requirements.txt
./.venv/bin/python -m vista.main
```

La semilla predeterminada es `12345`. Añade `--semilla 42` al comando de ejecución para cambiarla. Usa `--salida` para elegir otra carpeta y `--help` para ver las opciones.

En `resultados_python/` se guardan `resultados_python.csv` y `convergencia_python.png`.

## Estructura

- `modelo/` contiene el generador y la simulación.
- `controlador/` coordina el cálculo y la exportación.
- `vista/` contiene `main.py` y genera el CSV y la gráfica.
