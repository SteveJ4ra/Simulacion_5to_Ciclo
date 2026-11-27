from dataclasses import dataclass
import numpy as np

from modelo.generador import GeneradorLCG
from modelo.distribuciones import transformar


@dataclass
class Resumen:
    distribucion: str
    tasa: float | None
    media_teorica: float
    media: float
    varianza_teorica: float
    varianza: float

    @property
    def error_media(self) -> float:
        return abs(self.media - self.media_teorica) / self.media_teorica * 100

    @property
    def error_varianza(self) -> float:
        return abs(self.varianza - self.varianza_teorica) / self.varianza_teorica * 100


@dataclass
class Experimento:
    uniformes: np.ndarray
    exponenciales: dict[float, np.ndarray]
    resumenes: list[Resumen]


def resumir(nombre, tasa, valores, media_teorica, varianza_teorica):
    # ddof=1 calcula la varianza muestral, con divisor N-1.
    return Resumen(nombre, tasa, media_teorica, float(np.mean(valores)),
                   varianza_teorica, float(np.var(valores, ddof=1)))


def simular(cantidad: int, semilla: int) -> Experimento:
    if not 2 <= cantidad <= 1_000_000:
        raise ValueError("La cantidad debe estar entre 2 y 1000000.")
    generador = GeneradorLCG(semilla)
    uniformes = np.array([generador.siguiente() for _ in range(cantidad)])
    resumenes = [resumir("Uniforme", None, uniformes, 0.5, 1 / 12)]
    exponenciales = {}
    for tasa in (0.5, 1.0, 2.0):
        valores = transformar(uniformes, tasa)
        exponenciales[tasa] = valores
        resumenes.append(resumir("Exponencial", tasa, valores, 1 / tasa, 1 / tasa**2))
    return Experimento(uniformes, exponenciales, resumenes)
