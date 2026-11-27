from pathlib import Path
from modelo.distribucion import Distribucion
from modelo.simulacion import simular
from vista.exportacion import guardar_muestra, guardar_resumen
from vista.grafica import guardar_grafica


def ejecutar(semilla: int, carpeta: Path):
    resultados = []
    for potencia in (1, 2):
        for cantidad in (1000, 5000, 10000):
            resultados.append(simular(cantidad, semilla, Distribucion(potencia)))
    carpeta.mkdir(parents=True, exist_ok=True)
    for resultado in resultados:
        guardar_muestra(resultado, carpeta)
        guardar_grafica(resultado, carpeta)
    guardar_resumen(resultados, carpeta, semilla)
    return resultados
