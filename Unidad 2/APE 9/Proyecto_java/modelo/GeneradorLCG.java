package modelo;

public class GeneradorLCG {
    private long estado;

    public GeneradorLCG(long semilla) {
        if (semilla < 0 || semilla > 4294967295L) {
            throw new IllegalArgumentException("Semilla entre 0 y 4294967295.");
        }
        estado = semilla;
    }

    public double siguiente() {
        estado = (1664525L * estado + 1013904223L) % 4294967296L;
        // El desplazamiento evita los extremos 0 y 1.
        return (estado + 0.5) / 4294967296.0;
    }
}
