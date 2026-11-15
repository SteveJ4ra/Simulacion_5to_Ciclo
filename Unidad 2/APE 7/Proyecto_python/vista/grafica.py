from math import pi
from pathlib import Path

import matplotlib

matplotlib.use("Agg")
import matplotlib.pyplot as plt

from modelo.monte_carlo import Resultado


def guardar_grafica(resultados: list[Resultado], carpeta: Path):
    fig, eje = plt.subplots(figsize=(8, 4))
    eje.plot([r.puntos for r in resultados], [r.estimacion for r in resultados], "o-", label="Estimación")
    eje.axhline(pi, color="red", linestyle="--", label="π de referencia")
    eje.set(xscale="log", xlabel="Número de puntos (escala logarítmica)",
            ylabel="π estimado", title="Convergencia de Monte Carlo")
    eje.grid(alpha=0.3)
    eje.legend()
    fig.tight_layout()
    fig.savefig(carpeta / "convergencia_python.png", dpi=150)
    plt.close(fig)
