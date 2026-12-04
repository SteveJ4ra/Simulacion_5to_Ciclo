# APE 10 - Distribuciones de probabilidad

## Autores

- **Ana Panamito**
- **Anderson Coello**
- **Steven Jumbo**
- **Yandri Piscocama**

Carrera de Computación — Universidad Nacional de Loja.

## Proyectos

- [Python](Proyecto_python/README.md)
- [Java](Proyecto_java/README.md)

Ambos siguen MVC. El modelo contiene las estrategias de las nueve distribuciones y la simulación; el controlador coordina la ejecución; la vista contiene el ejecutable, las gráficas y la exportación.

## Parámetros de las distribuciones

Se utiliza una semilla fija (`42`) y 10.000 muestras por distribución para facilitar la reproducibilidad.

| Distribución | Parámetros utilizados |
|:--|:--|
| Uniforme | mínimo = 0, máximo = 10 |
| Beta | α = 2, β = 5 |
| Erlang | forma k = 3, tasa λ = 2 |
| Triangular | mínimo = 0, moda = 5, máximo = 10 |
| Exponencial | tasa λ = 1.5 |
| Gamma | forma α = 2, escala θ = 2 |
| Poisson | tasa λ = 4 |
| Johnson SU | γ = 0, δ = 1, ubicación ξ = 0, escala λ = 1 |
| Normal | media μ = 0, desviación estándar σ = 1 |

## Elección de parámetros

Uniforme y triangular comparten [0,10] para comparar una densidad constante con otra concentrada en 5. Beta(2,5) representa proporciones pequeñas. Erlang usa tres fases de tasa 2. Exponencial usa tasa 1.5. Gamma(2,2) produce tiempos más dispersos. Poisson(4) representa conteos. Johnson SU usa parámetros estándar para mostrar colas largas y simétricas; normal(0,1) sirve como referencia.

## Aceptación-rechazo

Se generan 10 000 valores aceptados por distribución. La propuesta g es la misma distribución objetivo f, generada con las bibliotecas. Se elige M=2 y se acepta si U <= 0.5. Así, M*g cubre f y la eficiencia teórica es 50 %. El CSV incluye candidatos, aceptados, rechazados y tasa medida. Ese 50 % es una elección del experimento, no una propiedad universal de las nueve distribuciones.

Este rechazo ilustra el conteo y la eficiencia, pero no mejora la generación: los candidatos ya siguen f. No se presenta como un generador de propósito general a partir de una propuesta diferente. El criterio general de aceptación es U ≤ f(X)/(M g(X)). [[2]](https://luc.devroye.org/chapter_two.pdf)

## Resultados

`results/comparacion.csv`: media, varianza, desviación estándar y aceptación. `results/graficos`: nueve gráficos con las distribuciones y ambas medias. `results/resumen.txt`: parámetros generales. La varianza usa N-1. Python y Java tienen generadores distintos, por lo que no se esperan muestras idénticas.

## Aplicaciones en Computación

- **Uniforme:** selección aleatoria de recursos o distribución de tareas con igual probabilidad.
- **Beta:** modelado de proporciones de utilización de CPU o tasas de éxito entre 0 y 1.
- **Erlang:** modelado de tiempos de servicio compuestos por varias fases exponenciales.
- **Triangular:** estimación de duración de procesos cuando se conocen el mínimo, máximo y valor más probable.
- **Exponencial:** tiempo entre solicitudes o fallos cuando ocurren a una tasa constante.
- **Gamma:** duración total de varias etapas de procesamiento.
- **Poisson:** cantidad de solicitudes, paquetes o errores que ocurren en un intervalo.
- **Johnson SU:** modelado flexible de variaciones con colas largas; esta parametrización es simétrica, no modela latencias positivas por sí sola.
- **Normal:** representación de ruido de medición y variaciones agregadas del rendimiento.

## Preguntas de control y respuestas

**1. ¿Cuál es la diferencia entre una función de densidad de probabilidad y una función de distribución acumulada?**

La función de densidad describe cómo se distribuye la probabilidad en una variable continua. La función de distribución acumulada indica la probabilidad de que la variable tome un valor menor o igual que un valor determinado.

**2. ¿Qué representa la esperanza matemática de una variable aleatoria?**

Representa el valor promedio esperado de la variable aleatoria a largo plazo.

**3. ¿Qué información proporciona la varianza sobre el comportamiento de una distribución?**

Mide la dispersión de los valores respecto de la media. Una varianza mayor indica una mayor dispersión.

**4. ¿Cuál es la diferencia entre una variable aleatoria discreta y una continua?**

Una variable discreta toma valores individuales contables; una variable continua puede tomar cualquier valor dentro de un intervalo.

**5. ¿Qué diferencia existe entre la media teórica y la media experimental?**

La media teórica se obtiene de las propiedades matemáticas de la distribución; la media experimental se calcula a partir de las muestras generadas.

**6. ¿Por qué los resultados obtenidos mediante generación aleatoria no coinciden exactamente con los valores teóricos?**

Porque una muestra finita presenta variabilidad aleatoria y no representa de forma exacta todos los posibles resultados de la distribución.

**7. ¿Qué sucede con la precisión de las estimaciones estadísticas cuando aumenta el número de muestras?**

Con muestras independientes y bajo las condiciones del modelo, las estimaciones suelen estabilizarse al aumentar la cantidad de datos. Esto no garantiza una mejora en cada ejecución. [[1]](https://ocw.mit.edu/courses/res-6-012-introduction-to-probability-spring-2018/d973b10c2587781f86ca4f2aff49098f_MITRES_6_012S18_Textbook.pdf)

**8. ¿En qué situaciones reales de Computación se puede utilizar la distribución de Poisson?**

Para modelar la cantidad de solicitudes que recibe un servidor, paquetes que llegan a una red o errores que ocurren durante un intervalo, siempre que se cumplan los supuestos del modelo.

**9. ¿Qué ventajas ofrece la distribución normal en el modelado de fenómenos aleatorios?**

Es simétrica y permite aproximar sumas de muchas variables independientes con la misma distribución y varianza finita, mediante el teorema central del límite. [[1]](https://ocw.mit.edu/courses/res-6-012-introduction-to-probability-spring-2018/d973b10c2587781f86ca4f2aff49098f_MITRES_6_012S18_Textbook.pdf)

**10. ¿Por qué no todas las distribuciones de probabilidad son apropiadas para representar cualquier fenómeno?**

Porque cada distribución tiene propiedades y supuestos diferentes. La elección debe corresponder al tipo de variable y al comportamiento observado en el sistema real.
