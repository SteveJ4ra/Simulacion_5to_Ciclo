from dataclasses import dataclass
from time import perf_counter
import math

from modelo.generador import GeneradorLCG

TAMANOS = (1_000, 10_000, 100_000, 1_000_000)


@dataclass
class Resultado:
    puntos: int
    dentro: int
    estimacion: float
    error: float
    segundos: float


def simular(semilla: int) -> list[Resultado]:
    generador = GeneradorLCG(semilla)
    dentro = 0
    resultados = []
    puntos_previos = 0
    segundos = 0.0
    for puntos in TAMANOS:
        # Cada muestra amplía la anterior usando la misma secuencia.
        inicio = perf_counter()
        for _ in range(puntos - puntos_previos):
            x = generador.siguiente()
            y = generador.siguiente()
            if x * x + y * y <= 1:
                dentro += 1
        segundos += perf_counter() - inicio
        estimacion = 4 * dentro / puntos
        resultados.append(Resultado(puntos, dentro, estimacion,
                                    abs(math.pi - estimacion), segundos))
        puntos_previos = puntos
    return resultados
