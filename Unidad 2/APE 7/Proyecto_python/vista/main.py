import argparse
from controlador.controlador import ejecutar


def main():
    parser = argparse.ArgumentParser(description="Estimación de pi mediante Monte Carlo")
    parser.add_argument("--semilla", type=int, default=12345)
    parser.add_argument("--salida", default="resultados_python")
    args = parser.parse_args()
    try:
        resultados = ejecutar(args.semilla, args.salida)
    except (ValueError, OSError) as error:
        parser.exit(1, f"Error: {error}\n")

    print(" Puntos     Dentro      pi estimado   Error absoluto   Tiempo (s)")
    for r in resultados:
        print(f"{r.puntos:>8} {r.dentro:>10} {r.estimacion:>15.8f} {r.error:>15.8f} {r.segundos:>12.6f}")
    print(f"Resultados guardados en {args.salida}")


if __name__ == "__main__":
    main()
