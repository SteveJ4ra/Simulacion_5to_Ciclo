package vista;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import modelo.MonteCarlo.Resultado;

public final class Grafica {
    public static void guardar(List<Resultado> resultados, Path carpeta) throws IOException {
        StringBuilder svg = new StringBuilder(
                "<svg xmlns=\"http://www.w3.org/2000/svg\" viewBox=\"0 0 800 400\">"
                + "<rect width=\"800\" height=\"400\" fill=\"white\"/>"
                + "<g font-family=\"sans-serif\" font-size=\"16\">"
                + "<text x=\"230\" y=\"30\">Estimación de π por Monte Carlo</text>"
                + "<text x=\"415\" y=\"390\" text-anchor=\"middle\">Número de puntos (escala logarítmica)</text>"
                + "<text transform=\"translate(34 200) rotate(-90)\" text-anchor=\"middle\">π estimado</text>"
                + "<path d=\"M80 55 V340 H750\" fill=\"none\" stroke=\"black\"/>");
        double minimo = Math.PI;
        double maximo = Math.PI;
        for (Resultado r : resultados) {
            minimo = Math.min(minimo, r.estimacion());
            maximo = Math.max(maximo, r.estimacion());
        }
        double margen = Math.max((maximo - minimo) * 0.15, 0.001);
        minimo -= margen;
        maximo += margen;
        double yPi = 340 - (Math.PI - minimo) * 280 / (maximo - minimo);
        svg.append(String.format(Locale.ROOT,
                "<line x1=\"80\" x2=\"750\" y1=\"%.2f\" y2=\"%.2f\" stroke=\"red\" stroke-dasharray=\"6 4\"/>",
                yPi, yPi));
        svg.append("<text x=\"650\" y=\"50\" fill=\"red\">π de referencia</text>");
        StringBuilder puntos = new StringBuilder();
        for (int i = 0; i < resultados.size(); i++) {
            Resultado r = resultados.get(i);
            double x = 120 + i * 190;
            double y = 340 - (r.estimacion() - minimo) * 280 / (maximo - minimo);
            puntos.append(String.format(Locale.ROOT, "%.2f,%.2f ", x, y));
            svg.append(String.format(Locale.ROOT,
                    "<circle cx=\"%.2f\" cy=\"%.2f\" r=\"4\" fill=\"#245a92\"/>"
                    + "<text x=\"%.2f\" y=\"365\" text-anchor=\"middle\">%d</text>"
                    + "<text x=\"%.2f\" y=\"%.2f\" text-anchor=\"middle\">%.5f</text>",
                    x, y, x, r.puntos(), x, y - 10, r.estimacion()));
        }
        svg.append("<polyline points=\"").append(puntos)
                .append("\" fill=\"none\" stroke=\"#245a92\"/></g></svg>");
        Files.writeString(carpeta.resolve("convergencia_java.svg"), svg.toString(), StandardCharsets.UTF_8);
    }
}
