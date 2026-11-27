from pathlib import Path
from modelo.experimento import simular
from vista.exportacion import guardar_datos
from vista.grafica import guardar_graficas


def ejecutar(cantidad: int, semilla: int, destino: Path):
    experimento = simular(cantidad, semilla)
    destino.mkdir(parents=True, exist_ok=True)
    guardar_datos(experimento, destino, semilla)
    guardar_graficas(experimento, destino)
    return experimento
