MODULO = 2**32
MULTIPLICADOR = 1_664_525
INCREMENTO = 1_013_904_223


class GeneradorLCG:
    def __init__(self, semilla: int):
        if type(semilla) is not int or not 0 <= semilla < MODULO:
            raise ValueError("La semilla debe estar entre 0 y 4294967295.")
        self._estado = semilla

    def siguiente(self) -> float:
        self._estado = (MULTIPLICADOR * self._estado + INCREMENTO) % MODULO
        return self._estado / MODULO
