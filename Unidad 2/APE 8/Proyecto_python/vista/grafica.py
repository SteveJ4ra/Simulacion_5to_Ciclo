from pathlib import Path
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import numpy as np

from modelo.distribuciones import densidad
from modelo.experimento import Experimento


def guardar_graficas(experimento: Experimento, carpeta: Path):
    figura, eje = plt.subplots(figsize=(9, 5))
    eje.hist(experimento.uniformes, bins=40, range=(0, 1), density=True,
             color="steelblue", alpha=0.7, label="Muestra")
    eje.plot([0, 1], [1, 1], color="darkred", label="Densidad teórica")
    eje.set(title="Distribución uniforme U(0,1)", xlabel="Valor", ylabel="Densidad")
    eje.legend()
    figura.tight_layout()
    figura.savefig(carpeta / "uniforme.png", dpi=150)
    plt.close(figura)

    figura, ejes = plt.subplots(1, 3, figsize=(15, 5))
    for eje, (tasa, valores) in zip(ejes, experimento.exponenciales.items()):
        limite = float(valores.max())
        x = np.linspace(0, limite, 400)
        eje.hist(valores, bins=40, range=(0, limite), density=True,
                 color="steelblue", alpha=0.7, label="Muestra")
        eje.plot(x, densidad(x, tasa), color="darkred", label="Densidad teórica")
        eje.set(title=f"Exponencial, lambda = {tasa}", xlabel="Tiempo", ylabel="Densidad")
        eje.legend()
    figura.tight_layout()
    figura.savefig(carpeta / "exponenciales.png", dpi=150)
    plt.close(figura)

    figura, eje = plt.subplots(figsize=(9, 5))
    limite = max(float(v.max()) for v in experimento.exponenciales.values())
    bordes = np.linspace(0, limite, 61)
    x = np.linspace(0, limite, 500)
    for tasa, valores in experimento.exponenciales.items():
        linea, = eje.plot(x, densidad(x, tasa), label=f"Teórica, lambda={tasa}")
        eje.hist(valores, bins=bordes, density=True, histtype="step",
                 color=linea.get_color(), label=f"Muestra, lambda={tasa}")
    eje.set(title="Comparación de tasas", xlabel="Tiempo", ylabel="Densidad")
    eje.legend()
    figura.tight_layout()
    figura.savefig(carpeta / "comparacion_tasas.png", dpi=150)
    plt.close(figura)
