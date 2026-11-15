from pathlib import Path

from modelo.monte_carlo import Resultado, simular
from vista.exportacion import guardar_csv
from vista.grafica import guardar_grafica


def ejecutar(semilla: int, destino: str) -> list[Resultado]:
    resultados = simular(semilla)
    carpeta = Path(destino)
    carpeta.mkdir(parents=True, exist_ok=True)
    guardar_csv(resultados, semilla, carpeta)
    guardar_grafica(resultados, carpeta)
    return resultados
