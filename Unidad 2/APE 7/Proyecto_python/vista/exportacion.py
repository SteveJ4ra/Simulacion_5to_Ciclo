import csv
from pathlib import Path

from modelo.monte_carlo import Resultado


def guardar_csv(resultados: list[Resultado], semilla: int, carpeta: Path):
    with (carpeta / "resultados_python.csv").open("w", encoding="utf-8", newline="") as archivo:
        escritor = csv.writer(archivo)
        escritor.writerow(["lenguaje", "semilla", "puntos", "dentro", "pi", "error_absoluto", "segundos"])
        for r in resultados:
            escritor.writerow(["Python", semilla, r.puntos, r.dentro,
                                f"{r.estimacion:.12f}", f"{r.error:.12f}", f"{r.segundos:.9f}"])
