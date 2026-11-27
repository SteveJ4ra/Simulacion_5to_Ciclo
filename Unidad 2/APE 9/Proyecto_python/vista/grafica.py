from pathlib import Path
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
import numpy as np
from modelo.simulacion import Resultado
from vista.exportacion import nombre


def guardar_grafica(resultado: Resultado, carpeta: Path):
    figura, (puntos, histograma) = plt.subplots(1, 2, figsize=(12, 5))
    x = np.linspace(0, 1, 300)
    mascara = resultado.aceptados
    for seleccion, etiqueta, color in ((mascara, "Aceptados", "seagreen"),
                                        (~mascara, "Rechazados", "tomato")):
        puntos.scatter(resultado.candidatos[seleccion], resultado.uniformes[seleccion],
                       s=5, alpha=0.35, color=color, label=etiqueta, rasterized=True)
    puntos.plot(x, x**resultado.distribucion.potencia, color="black", label="Criterio U <= X^p")
    puntos.set(xlabel="Candidato X", ylabel="Uniforme U", xlim=(0, 1), ylim=(0, 1), title="Aceptación y rechazo")
    puntos.legend()
    muestra = resultado.candidatos[mascara]
    if len(muestra) > 0:
        histograma.hist(muestra, bins=40, range=(0, 1), density=True,
                        alpha=0.65, color="steelblue", label="Muestra aceptada")
    else:
        histograma.text(0.1, 0.5, "No hubo candidatos aceptados", transform=histograma.transAxes)
    histograma.plot(x, resultado.distribucion.densidad(x), color="darkred", label="Densidad teórica")
    histograma.set(xlabel="Valor X", ylabel="Densidad", title="Distribución de los aceptados")
    histograma.legend()
    figura.suptitle(f"f(x)={resultado.distribucion.constante}x^{resultado.distribucion.potencia}, N={resultado.cantidad}, eficiencia={resultado.eficiencia:.2f}%")
    figura.tight_layout()
    figura.savefig(carpeta / f"{nombre(resultado)}.png", dpi=150)
    plt.close(figura)
