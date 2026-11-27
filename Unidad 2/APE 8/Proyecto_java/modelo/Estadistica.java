package modelo;

public class Estadistica {
    public record Resumen(String distribucion, Double tasa, double mediaTeorica,
                          double media, double varianzaTeorica, double varianza) {
        public double errorMedia() {
            return Math.abs(media - mediaTeorica) / mediaTeorica * 100;
        }
        public double errorVarianza() {
            return Math.abs(varianza - varianzaTeorica) / varianzaTeorica * 100;
        }
    }

    public static Resumen resumir(String nombre, Double tasa, double[] valores,
                                  double mediaTeorica, double varianzaTeorica) {
        double suma = 0;
        for (double valor : valores) {
            suma += valor;
        }
        double media = suma / valores.length;
        double cuadrados = 0;
        for (double valor : valores) {
            cuadrados += (valor - media) * (valor - media);
        }
        double varianza = cuadrados / (valores.length - 1);
        return new Resumen(nombre, tasa, mediaTeorica, media, varianzaTeorica, varianza);
    }
}
