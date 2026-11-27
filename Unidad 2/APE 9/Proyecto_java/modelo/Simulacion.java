package modelo;

public class Simulacion {
    public record Resultado(Distribucion distribucion, double[] candidatos,
                            double[] uniformes, boolean[] aceptados, int totalAceptados) {
        public int cantidad() { return candidatos.length; }
        public double eficiencia() { return totalAceptados * 100.0 / cantidad(); }
    }
    public static Resultado simular(int cantidad, long semilla, Distribucion distribucion) {
        if (cantidad < 1 || cantidad > 1000000) {
            throw new IllegalArgumentException("Cantidad entre 1 y 1000000.");
        }
        GeneradorLCG generador = new GeneradorLCG(semilla);
        double[] candidatos = new double[cantidad];
        double[] uniformes = new double[cantidad];
        boolean[] aceptados = new boolean[cantidad];
        int total = 0;
        for (int i = 0; i < cantidad; i++) {
            double x = generador.siguiente();
            double u = generador.siguiente();
            candidatos[i] = x;
            uniformes[i] = u;
            aceptados[i] = u <= distribucion.probabilidadAceptacion(x);
            if (aceptados[i]) { total++; }
        }
        return new Resultado(distribucion, candidatos, uniformes, aceptados, total);
    }
}
