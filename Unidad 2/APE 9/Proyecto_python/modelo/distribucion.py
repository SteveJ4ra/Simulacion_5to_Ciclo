from dataclasses import dataclass
import numpy as np


@dataclass(frozen=True)
class Distribucion:
    potencia: int

    def __post_init__(self):
        if self.potencia not in (1, 2):
            raise ValueError("La potencia debe ser 1 o 2.")

    @property
    def constante(self) -> int:
        return self.potencia + 1

    def densidad(self, x):
        valores = np.asarray(x)
        return np.where((valores >= 0) & (valores <= 1),
                        self.constante * valores**self.potencia, 0.0)

    def probabilidad_aceptacion(self, x: float) -> float:
        # g(x)=1 y M=potencia+1, por lo que f(x)/(M*g(x)) = x**potencia.
        return x**self.potencia
