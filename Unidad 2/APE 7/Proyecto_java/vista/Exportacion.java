package vista;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import modelo.MonteCarlo.Resultado;

public final class Exportacion {
    public static void guardarCsv(List<Resultado> resultados, long semilla, Path carpeta) throws IOException {
        StringBuilder csv = new StringBuilder("lenguaje,semilla,puntos,dentro,pi,error_absoluto,segundos\n");
        for (Resultado r : resultados) {
            csv.append(String.format(Locale.ROOT, "Java,%d,%d,%d,%.12f,%.12f,%.9f%n",
                    semilla, r.puntos(), r.dentro(), r.estimacion(), r.error(), r.segundos()));
        }
        Files.writeString(carpeta.resolve("resultados_java.csv"), csv.toString(), StandardCharsets.UTF_8);
    }
}
