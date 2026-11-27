# APE 8 - Transformada inversa

Generación de 10 000 valores uniformes U(0,1) y transformación a variables exponenciales con tasas 0.5, 1 y 2.

Cada implementación muestra los primeros 10 pares de valores, compara la media y la varianza con la teoría y guarda los datos y las gráficas. La varianza experimental usa el divisor N-1. Los errores se expresan en porcentaje respecto al valor teórico.

## Proyectos

- [Python](Proyecto_python/README.md): NumPy y Matplotlib.
- [Java](Proyecto_java/README.md): JDK 21, sin dependencias externas.

Ambos usan MVC: `modelo` genera los valores y calcula las estadísticas; `controlador` coordina la ejecución; `vista` contiene el punto de entrada, exportación y gráficas.

Se usa X = -ln(1-U)/lambda. El generador LCG y la semilla son iguales en ambos proyectos; las muestras coinciden salvo diferencias mínimas de redondeo al calcular logaritmos. Cambiar la semilla cambia los datos. Se reutiliza la misma muestra uniforme para comparar las tasas.

Los resultados se guardan en CSV y PNG. Las gráficas representan densidades, no conteos, para poder compararlas con las curvas teóricas. El entorno virtual y los resultados generados están excluidos de Git.

## Preguntas de control

### 1. ¿Por qué es necesario generar primero números aleatorios uniformes para aplicar el método de la Transformada Inversa?

U representa una probabilidad elegida uniformemente entre 0 y 1. Al calcular X = F⁻¹(U), se obtiene la distribución buscada; con otra distribución de entrada, esa propiedad no se mantiene en general. [[1]](https://luc.devroye.org/chapter_two.pdf)

### 2. ¿Qué relación existe entre la función de distribución acumulada y su función inversa?

F(x) devuelve la probabilidad acumulada hasta x; F⁻¹(u) devuelve el valor correspondiente a esa probabilidad. En la exponencial, despejar F(x) = u da X = −ln(1−u)/λ.

### 3. ¿Por qué la distribución exponencial presenta una mayor concentración de valores cerca de cero?

Su densidad f(x) = λe⁻λˣ alcanza su máximo en cero y disminuye al aumentar x. Por eso, intervalos del mismo ancho cerca de cero tienen mayor probabilidad que otros más alejados.

### 4. ¿Qué sucede con la media y la varianza cuando aumenta el parámetro λ?

Ambas disminuyen: la media es 1/λ y la varianza es 1/λ². Al pasar de λ = 0.5 a λ = 2, la media baja de 2 a 0.5 y la varianza de 4 a 0.25.

### 5. ¿Por qué existen diferencias entre las medidas estadísticas experimentales y las teóricas?

Las medidas experimentales se calculan con una muestra finita que cambia con la semilla. Los valores teóricos describen la distribución completa. Usar más datos suele reducir las diferencias, pero no garantiza una mejora en cada ejecución.

### 6. ¿Qué ventajas ofrece el método de la Transformada Inversa frente a la generación directa de variables aleatorias?

Permite generar variables con una fórmula conocida y fácil de revisar. Si la inversa es sencilla, transforma cada uniforme sin rechazos. Una función de biblioteca puede ser más rápida; la ventaja no es universal. [[1]](https://luc.devroye.org/chapter_two.pdf)

### 7. ¿En qué situaciones reales podría utilizarse una distribución exponencial para modelar tiempos de espera?

En tiempos entre llegadas de clientes o paquetes de red, cuando se pueden modelar como un proceso de Poisson con tasa constante. Esto supone intervalos independientes con la misma distribución; no sirve para cualquier sistema de llegadas. [[2]](https://ocw.mit.edu/courses/6-262-discrete-stochastic-processes-spring-2011/3a19ce0e02d0008877351bfa24f3716a_MIT6_262S11_chap02.pdf)
