package modelo;

public class Distribuciones {
    public static double[] transformar(double[] uniformes, double tasa) {
        if (!Double.isFinite(tasa) || tasa <= 0) {
            throw new IllegalArgumentException("La tasa debe ser finita y mayor que cero.");
        }
        double[] valores = new double[uniformes.length];
        for (int i = 0; i < uniformes.length; i++) {
            double u = uniformes[i];
            if (!Double.isFinite(u) || u <= 0 || u >= 1) {
                throw new IllegalArgumentException("Los uniformes deben estar dentro de (0, 1).");
            }
            valores[i] = -Math.log1p(-u) / tasa;
        }
        return valores;
    }

    public static double densidad(double x, double tasa) {
        if (x < 0) {
            return 0;
        }
        return tasa * Math.exp(-tasa * x);
    }
}
