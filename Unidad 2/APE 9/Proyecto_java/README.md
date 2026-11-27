# APE 9 en Java

Simula aceptación-rechazo para f(x)=2x y f(x)=3x² en [0,1]. Compara tres tamaños de candidatos y sus eficiencias con la teoría.

## Requisitos

JDK 21 o superior. Sin dependencias externas.

## Instalación y ejecución

Ejecuta desde esta carpeta.

Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d bin vista/Main.java
java -cp bin vista.Main
```

Linux y macOS:

```bash
javac -encoding UTF-8 -d bin vista/Main.java
java -cp bin vista.Main
```

En Ubuntu/Lubuntu, instala `python3-venv` si falta el módulo venv (solo Python).

## Uso

La semilla predeterminada es 12345. Agrega `--semilla 2026` para cambiarla o `--salida otra_carpeta` para cambiar el destino. La semilla debe ser un entero entre 0 y 4294967295.

Se ejecutan automáticamente los seis escenarios de la guía. N representa candidatos, no la cantidad final de aceptados.

## Estructura

- `modelo`: generador LCG, distribución objetivo y algoritmo de simulación.
- `controlador`: coordina los escenarios y sus salidas.
- `vista`: entrada ejecutable, exportación CSV y gráficas.

## Resultados

Se guardan en `resultados_java`: `resumen.csv`, `parametros.txt` y un CSV y PNG por escenario. Por ejemplo, `potencia_1_N_10000.png` muestra los puntos aceptados/rechazados y el histograma de los aceptados junto a f(x)=2x. La potencia 2 corresponde a f(x)=3x².

Las gráficas se guardan sin abrir ventanas. La diferencia respecto a la eficiencia teórica se expresa en puntos porcentuales. El entorno virtual, los archivos compilados y las salidas están excluidos de Git.
