package modelo;

import java.util.ArrayList;
import java.util.List;

public class Experimento {
    public static final double[] TASAS = {0.5, 1.0, 2.0};
    public record Resultado(double[] uniformes, double[][] exponenciales,
                            List<Estadistica.Resumen> resumenes) {}

    public static Resultado simular(int cantidad, long semilla) {
        if (cantidad < 2 || cantidad > 1000000) {
            throw new IllegalArgumentException("Cantidad entre 2 y 1000000.");
        }
        GeneradorLCG generador = new GeneradorLCG(semilla);
        double[] uniformes = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            uniformes[i] = generador.siguiente();
        }
        List<Estadistica.Resumen> resumenes = new ArrayList<>();
        resumenes.add(Estadistica.resumir("Uniforme", null, uniformes, 0.5, 1.0 / 12));
        double[][] exponenciales = new double[TASAS.length][];
        for (int i = 0; i < TASAS.length; i++) {
            double tasa = TASAS[i];
            exponenciales[i] = Distribuciones.transformar(uniformes, tasa);
            resumenes.add(Estadistica.resumir("Exponencial", tasa, exponenciales[i],
                                            1 / tasa, 1 / (tasa * tasa)));
        }
        return new Resultado(uniformes, exponenciales, resumenes);
    }
}
