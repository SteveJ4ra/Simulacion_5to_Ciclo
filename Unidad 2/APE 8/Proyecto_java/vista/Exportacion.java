package vista;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedWriter;
import modelo.Experimento;
import modelo.Estadistica.Resumen;

public class Exportacion {
    public static void guardar(Experimento.Resultado resultado, Path carpeta, long semilla)
            throws IOException {
        try (BufferedWriter archivo = Files.newBufferedWriter(carpeta.resolve("muestras.csv"), StandardCharsets.UTF_8)) {
            archivo.write("indice,uniforme,exponencial_0.5,exponencial_1.0,exponencial_2.0\n");
            for (int i = 0; i < resultado.uniformes().length; i++) {
                archivo.write((i + 1) + "," + resultado.uniformes()[i]);
                for (double[] muestra : resultado.exponenciales()) {
                    archivo.write("," + muestra[i]);
                }
                archivo.newLine();
            }
        }
        try (BufferedWriter archivo = Files.newBufferedWriter(carpeta.resolve("estadisticas.csv"), StandardCharsets.UTF_8)) {
            archivo.write("distribucion,tasa,media_teorica,media,varianza_teorica,varianza,error_media,error_varianza\n");
            for (Resumen r : resultado.resumenes()) {
                String tasa = "";
                if (r.tasa() != null) {
                    tasa = r.tasa().toString();
                }
                archivo.write(r.distribucion() + "," + tasa + "," + r.mediaTeorica() + "," + r.media()
                        + "," + r.varianzaTeorica() + "," + r.varianza() + ","
                        + r.errorMedia() + "," + r.errorVarianza() + "\n");
            }
        }
        Files.writeString(carpeta.resolve("parametros.txt"), "N=" + resultado.uniformes().length
                + "\nSemilla=" + semilla + "\nTasas=0.5, 1.0, 2.0\nVarianza muestral (N-1)\n", StandardCharsets.UTF_8);
    }
}
