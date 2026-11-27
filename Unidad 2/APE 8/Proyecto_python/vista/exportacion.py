import csv
from dataclasses import asdict
from pathlib import Path
from modelo.experimento import Experimento


def guardar_datos(experimento: Experimento, carpeta: Path, semilla: int):
    with (carpeta / "muestras.csv").open("w", newline="", encoding="utf-8") as archivo:
        escritor = csv.writer(archivo)
        escritor.writerow(["indice", "uniforme", "exponencial_0.5", "exponencial_1.0", "exponencial_2.0"])
        for i, uniforme in enumerate(experimento.uniformes):
            escritor.writerow([i + 1, uniforme, *[x[i] for x in experimento.exponenciales.values()]])
    filas = []
    for resumen in experimento.resumenes:
        fila = asdict(resumen)
        fila.update(error_media=resumen.error_media, error_varianza=resumen.error_varianza)
        filas.append(fila)
    with (carpeta / "estadisticas.csv").open("w", newline="", encoding="utf-8") as archivo:
        escritor = csv.DictWriter(archivo, fieldnames=list(filas[0]))
        escritor.writeheader()
        escritor.writerows(filas)
    (carpeta / "parametros.txt").write_text(
        f"N={len(experimento.uniformes)}\nSemilla={semilla}\nTasas=0.5, 1.0, 2.0\nVarianza muestral (N-1)\n",
        encoding="utf-8")
