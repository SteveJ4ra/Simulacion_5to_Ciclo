import math
import numpy as np


def transformar(uniformes: np.ndarray, tasa: float) -> np.ndarray:
    if not math.isfinite(tasa) or tasa <= 0:
        raise ValueError("La tasa debe ser finita y mayor que cero.")
    if not np.all(np.isfinite(uniformes) & (uniformes > 0) & (uniformes < 1)):
        raise ValueError("Los valores uniformes deben estar dentro de (0, 1).")
    return -np.log1p(-uniformes) / tasa


def densidad(x: np.ndarray, tasa: float) -> np.ndarray:
    return np.where(x >= 0, tasa * np.exp(-tasa * x), 0.0)
