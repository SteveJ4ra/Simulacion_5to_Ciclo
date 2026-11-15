package modelo;

import java.util.ArrayList;
import java.util.List;

public final class MonteCarlo {
    private static final int[] TAMANOS = {1000, 10000, 100000, 1000000};

    public record Resultado(int puntos, int dentro, double estimacion, double error, double segundos) {}

    public static List<Resultado> simular(long semilla) {
        GeneradorLCG generador = new GeneradorLCG(semilla);
        int dentro = 0;
        int puntosPrevios = 0;
        long nanosegundos = 0;
        List<Resultado> resultados = new ArrayList<>();
        for (int puntos : TAMANOS) {
            // Cada muestra amplía la anterior usando la misma secuencia.
            long inicio = System.nanoTime();
            for (int i = puntosPrevios; i < puntos; i++) {
                double x = generador.siguiente();
                double y = generador.siguiente();
                if (x * x + y * y <= 1) {
                    dentro++;
                }
            }
            nanosegundos += System.nanoTime() - inicio;
            double estimacion = 4.0 * dentro / puntos;
            double segundos = nanosegundos / 1_000_000_000.0;
            resultados.add(new Resultado(puntos, dentro, estimacion, Math.abs(Math.PI - estimacion), segundos));
            puntosPrevios = puntos;
        }
        return resultados;
    }
}
