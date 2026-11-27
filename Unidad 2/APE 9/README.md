# APE 9 - Aceptación-rechazo de Von Neumann

Generación de variables con densidad f(x)=2x en [0,1], propuesta uniforme g(x)=1 y M=2. Incluye la actividad complementaria f(x)=3x² con M=3.

Se ejecutan 1 000, 5 000 y 10 000 candidatos por distribución. El criterio es U <= X para el primer modelo y U <= X² para el segundo. La eficiencia se calcula como aceptados/candidatos × 100; las referencias teóricas son 50 % y 33.3333 %.

- [Proyecto Python](Proyecto_python/README.md)
- [Proyecto Java](Proyecto_java/README.md)

Ambos proyectos tienen carpetas modelo, vista y controlador. Usan el mismo LCG y semilla para comparar resultados. Cada escenario reinicia la semilla: los tamaños mayores amplían la misma secuencia y las distribuciones usan los mismos candidatos. Los escenarios no son réplicas independientes.

La propuesta permanece uniforme como indica la guía. Una propuesta más cercana a la distribución objetivo puede permitir una envolvente M menor y aumentar la eficiencia. Aquí se comparan dos objetivos con la misma propuesta.

No se garantiza que cada aumento de N acerque la eficiencia al valor teórico. Los histogramas se normalizan usando solo los candidatos aceptados.

## Preguntas de control

### 1. ¿Cuál es el fundamento matemático del método de aceptación-rechazo de Von Neumann?

Se genera X con densidad g y un uniforme U independiente. Si f(x) ≤ M g(x), aceptar cuando U ≤ f(X)/(M g(X)) hace que los valores aceptados sigan f. [[1]](https://luc.devroye.org/chapter_two.pdf)

### 2. ¿Por qué es necesario utilizar una constante M para aplicar este método?

M hace que M g(x) cubra toda la densidad objetivo y que el cociente de aceptación no supere 1. En esta práctica, M = 2 para f(x) = 2x y M = 3 para f(x) = 3x².

### 3. ¿Qué representa la variable aleatoria uniforme U en el algoritmo?

Es el valor auxiliar entre 0 y 1 que decide si se acepta el candidato X. Se compara con X en el primer modelo y con X² en el segundo. No es el valor final de la muestra.

### 4. ¿Por qué algunos candidatos generados son rechazados?

Porque su valor U supera el límite de aceptación. Esta selección cambia la distribución de los candidatos uniformes: al aceptar con probabilidad X o X², los valores mayores de X tienen más oportunidad de quedar en la muestra.

### 5. ¿Qué relación existe entre la constante M y la eficiencia del algoritmo?

Para densidades normalizadas y una envolvente válida, la probabilidad de aceptación es 1/M. Por tanto, la eficiencia teórica es 100/M: 50 % con M = 2 y aproximadamente 33.33 % con M = 3.

### 6. ¿Qué consecuencias tiene seleccionar una distribución propuesta muy diferente de la distribución objetivo?

Puede exigir un M mayor, aumentando los rechazos. Además, g debe cubrir el soporte de f y permitir una envolvente finita. [[1]](https://luc.devroye.org/chapter_two.pdf)

### 7. ¿Qué sucede con la precisión de los resultados cuando se incrementa el número de muestras?

En general, el histograma y la eficiencia experimental se acercan a sus referencias teóricas. La mejora no tiene que ser continua: una muestra mayor también puede alejarse un poco. Aquí N cuenta candidatos; la muestra final contiene solo los aceptados.

### 8. ¿En qué situaciones resulta conveniente utilizar aceptación-rechazo en lugar del método de la transformada inversa?

Cuando evaluar la densidad es sencillo, pero invertir su acumulada resulta difícil o costoso, y se dispone de una propuesta fácil de generar con buena aceptación. [[1]](https://luc.devroye.org/chapter_two.pdf)
