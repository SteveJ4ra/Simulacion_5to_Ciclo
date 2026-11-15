package modelo;

final class GeneradorLCG {
    private static final long MODULO = 1L << 32;
    private static final long MULTIPLICADOR = 1_664_525L;
    private static final long INCREMENTO = 1_013_904_223L;

    private long estado;

    GeneradorLCG(long semilla) {
        if (semilla < 0 || semilla >= MODULO) {
            throw new IllegalArgumentException("La semilla debe estar entre 0 y 4294967295.");
        }
        estado = semilla;
    }

    double siguiente() {
        estado = (MULTIPLICADOR * estado + INCREMENTO) % MODULO;
        return (double) estado / MODULO;
    }
}
