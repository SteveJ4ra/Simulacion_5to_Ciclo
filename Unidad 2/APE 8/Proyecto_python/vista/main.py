import argparse
from pathlib import Path
from controlador.controlador import ejecutar


def main():
    parser = argparse.ArgumentParser(description="Transformada inversa: uniforme y exponencial.")
    parser.add_argument("--cantidad", type=int, default=10000)
    parser.add_argument("--semilla", type=int, default=12345)
    parser.add_argument("--salida", type=Path, default=Path("resultados_python"))
    args = parser.parse_args()
    try:
        experimento = ejecutar(args.cantidad, args.semilla, args.salida)
    except (ValueError, OSError) as error:
        parser.exit(1, f"No se pudo ejecutar: {error}\n")
    print(f"Datos generados por muestra: {args.cantidad}. Semilla: {args.semilla}")
    print("Primeros 10 valores (U y X con lambda=0.5):")
    for u, x in zip(experimento.uniformes[:10], experimento.exponenciales[0.5][:10]):
        print(f"U={u:.8f}  X={x:.8f}")
    print("Distribucion lambda media_teorica media_muestra var_teorica var_muestra error_media(%) error_var(%)")
    for r in experimento.resumenes:
        print(f"{r.distribucion:12} {str(r.tasa):>5} {r.media_teorica:.6f} {r.media:.6f} "
              f"{r.varianza_teorica:.6f} {r.varianza:.6f} {r.error_media:.4f} {r.error_varianza:.4f}")
    print(f"CSV y graficas guardados en: {args.salida.resolve()}")


if __name__ == "__main__":
    main()
