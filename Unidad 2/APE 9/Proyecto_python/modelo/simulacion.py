from dataclasses import dataclass
import numpy as np
from modelo.generador import GeneradorLCG
from modelo.distribucion import Distribucion


@dataclass
class Resultado:
    distribucion: Distribucion
    candidatos: np.ndarray
    uniformes: np.ndarray
    aceptados: np.ndarray

    @property
    def cantidad(self) -> int:
        return len(self.candidatos)

    @property
    def total_aceptados(self) -> int:
        return int(np.count_nonzero(self.aceptados))

    @property
    def eficiencia(self) -> float:
        return self.total_aceptados / self.cantidad * 100


def simular(cantidad: int, semilla: int, distribucion: Distribucion) -> Resultado:
    if not 1 <= cantidad <= 1_000_000:
        raise ValueError("La cantidad debe estar entre 1 y 1000000.")
    generador = GeneradorLCG(semilla)
    candidatos = np.empty(cantidad)
    uniformes = np.empty(cantidad)
    aceptados = np.empty(cantidad, dtype=bool)
    for i in range(cantidad):
        x = generador.siguiente()
        u = generador.siguiente()
        candidatos[i] = x
        uniformes[i] = u
        aceptados[i] = u <= distribucion.probabilidad_aceptacion(x)
    return Resultado(distribucion, candidatos, uniformes, aceptados)
