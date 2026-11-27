# APE 8 en Python

Genera muestras uniformes y exponenciales por transformada inversa. Compara estadísticas y crea histogramas con sus densidades teóricas.

Requiere Python 3.13 o superior. Ejecuta los comandos desde esta carpeta.

## Windows (PowerShell)

```powershell
python -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r ..\requirements.txt
.\.venv\Scripts\python.exe -m vista.main
```

## Linux y macOS

```bash
python3 -m venv .venv
./.venv/bin/python -m pip install -r ../requirements.txt
./.venv/bin/python -m vista.main
```

En Ubuntu/Lubuntu, si falta el módulo venv, instala `python3-venv`.

## Uso

Se generan 10 000 datos por muestra con semilla 12345 y tasas 0.5, 1 y 2. Para cambiar la cantidad o la semilla, agrega `--cantidad 20000 --semilla 2026` al comando. Usa `--salida otra_carpeta` para elegir el destino.

La cantidad admite entre 2 y 1 000 000 datos y la semilla entre 0 y 4294967295. El máximo de datos es un límite práctico de esta aplicación.

## Estructura

- `modelo/generador.py`: números uniformes mediante LCG.
- `modelo/distribuciones.py`: transformada inversa y densidad exponencial.
- `modelo/experimento.py`: muestras y estadísticas.
- `controlador/controlador.py`: coordinación.
- `vista/main.py`: argumentos y salida en consola.
- `vista/exportacion.py`: archivos CSV y parámetros.
- `vista/grafica.py`: histogramas y curvas con Matplotlib.

## Resultados

En `resultados_python` se guardan `muestras.csv`, `estadisticas.csv`, `parametros.txt`, `uniforme.png`, `exponenciales.png` y `comparacion_tasas.png`. Las imágenes se guardan sin abrir ventanas; puedes abrirlas al terminar.
