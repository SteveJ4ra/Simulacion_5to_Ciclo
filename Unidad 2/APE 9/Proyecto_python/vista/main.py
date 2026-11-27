import argparse
from pathlib import Path
from controlador.controlador import ejecutar


def main():
    parser = argparse.ArgumentParser(description="Aceptación-rechazo de Von Neumann")
    parser.add_argument("--semilla", type=int, default=12345)
    parser.add_argument("--salida", type=Path, default=Path("resultados_python"))
    args = parser.parse_args()
    try:
        resultados = ejecutar(args.semilla, args.salida)
    except (ValueError, OSError) as error:
        parser.exit(1, f"No se pudo ejecutar: {error}\n")
    print(f"Semilla: {args.semilla}. Propuesta uniforme g(x)=1.")
    print("Potencia  M  Candidatos  Aceptados  Rechazados  Eficiencia(%)  Teorica(%)")
    for r in resultados:
        print(f"{r.distribucion.potencia:8} {r.distribucion.constante:2} {r.cantidad:11} "
              f"{r.total_aceptados:10} {r.cantidad-r.total_aceptados:11} {r.eficiencia:14.4f} "
              f"{100/r.distribucion.constante:11.4f}")
    print(f"CSV y graficas guardados en: {args.salida.resolve()}")


if __name__ == "__main__":
    main()
