import csv
from pathlib import Path
from modelo.simulacion import Resultado


def nombre(resultado: Resultado) -> str:
    return f"potencia_{resultado.distribucion.potencia}_N_{resultado.cantidad}"


def guardar_muestra(resultado: Resultado, carpeta: Path):
    with (carpeta / f"{nombre(resultado)}.csv").open("w", newline="", encoding="utf-8") as archivo:
        escritor = csv.writer(archivo)
        escritor.writerow(["indice", "x", "u", "aceptado"])
        for i, (x, u, aceptado) in enumerate(zip(resultado.candidatos, resultado.uniformes, resultado.aceptados)):
            escritor.writerow([i + 1, x, u, int(aceptado)])


def guardar_resumen(resultados: list[Resultado], carpeta: Path, semilla: int):
    with (carpeta / "resumen.csv").open("w", newline="", encoding="utf-8") as archivo:
        escritor = csv.writer(archivo)
        escritor.writerow(["potencia", "M", "candidatos", "aceptados", "rechazados", "eficiencia_porcentaje", "teorica_porcentaje", "diferencia_puntos_porcentuales"])
        for r in resultados:
            teorica = 100 / r.distribucion.constante
            escritor.writerow([r.distribucion.potencia, r.distribucion.constante, r.cantidad,
                               r.total_aceptados, r.cantidad - r.total_aceptados,
                               r.eficiencia, teorica, abs(r.eficiencia - teorica)])
    (carpeta / "parametros.txt").write_text(f"Semilla={semilla}\ng(x)=1 en [0,1]\nM=2 para f(x)=2x; M=3 para f(x)=3x^2\nCada escenario reinicia la semilla. N cuenta candidatos, no aceptados.\n", encoding="utf-8")
