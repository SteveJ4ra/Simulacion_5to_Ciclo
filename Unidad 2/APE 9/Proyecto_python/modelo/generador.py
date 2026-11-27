class GeneradorLCG:
    def __init__(self, semilla: int):
        if not 0 <= semilla < 2**32:
            raise ValueError("La semilla debe estar entre 0 y 4294967295.")
        self.estado = semilla

    def siguiente(self) -> float:
        self.estado = (1664525 * self.estado + 1013904223) % 2**32
        # El desplazamiento evita los extremos 0 y 1.
        return (self.estado + 0.5) / 2**32
