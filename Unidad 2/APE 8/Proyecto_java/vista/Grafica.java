package vista;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import javax.imageio.ImageIO;
import modelo.Distribuciones;
import modelo.Experimento;

public class Grafica {
    private static final Color[] COLORES = {new Color(40, 105, 170), new Color(195, 80, 35), new Color(35, 135, 80)};

    private static double maximo(double[] valores) {
        double maximo = 0;
        for (double valor : valores) {
            maximo = Math.max(maximo, valor);
        }
        return maximo;
    }

    private static double[] histograma(double[] valores, double limite, int clases) {
        double[] densidades = new double[clases];
        double ancho = limite / clases;
        for (double valor : valores) {
            int indice = Math.min((int) (valor / ancho), clases - 1);
            densidades[indice]++;
        }
        for (int i = 0; i < clases; i++) {
            densidades[i] /= valores.length * ancho;
        }
        return densidades;
    }

    private static void dibujar(Path archivo, String titulo, double[][] muestras,
                                 double[] tasas, double limite, boolean uniforme) throws IOException {
        int izquierda = 85;
        int arriba = 70;
        int ancho = 1000;
        int alto = 460;
        int clases = 40;
        double[][] barras = new double[muestras.length][];
        double ymax = 1;
        for (int j = 0; j < muestras.length; j++) {
            barras[j] = histograma(muestras[j], limite, clases);
            ymax = Math.max(ymax, maximo(barras[j]));
            if (!uniforme) {
                ymax = Math.max(ymax, tasas[j]);
            }
        }
        ymax *= 1.15;
        BufferedImage imagen = new BufferedImage(1200, 670, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 1200, 670);
        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 20));
        g.drawString(titulo, izquierda, 35);
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.drawString("Densidad", 15, 55);
        g.drawString("Valor / tiempo", 520, 580);
        for (int i = 0; i <= 5; i++) {
            int px = izquierda + i * ancho / 5;
            int py = arriba + alto - i * alto / 5;
            g.setColor(new Color(225, 225, 225));
            g.drawLine(izquierda, py, izquierda + ancho, py);
            g.setColor(Color.BLACK);
            g.drawString(String.format(Locale.US, "%.2f", limite * i / 5), px - 15, arriba + alto + 25);
            g.drawString(String.format(Locale.US, "%.2f", ymax * i / 5), 35, py + 5);
        }
        for (int j = 0; j < muestras.length; j++) {
            g.setColor(COLORES[j]);
            g.setStroke(new BasicStroke(1));
            for (int i = 0; i < clases; i++) {
                int x = izquierda + i * ancho / clases;
                int h = (int) (barras[j][i] / ymax * alto);
                g.drawRect(x, arriba + alto - h, ancho / clases, h);
            }
            g.setStroke(new BasicStroke(2.5f));
            int anteriorX = izquierda;
            double primeraDensidad = 1;
            if (!uniforme) {
                primeraDensidad = tasas[j];
            }
            int anteriorY = arriba + alto - (int) (primeraDensidad / ymax * alto);
            for (int i = 1; i <= 500; i++) {
                double x = limite * i / 500;
                double densidad = 1;
                if (!uniforme) {
                    densidad = Distribuciones.densidad(x, tasas[j]);
                }
                int px = izquierda + i * ancho / 500;
                int py = arriba + alto - (int) (densidad / ymax * alto);
                g.drawLine(anteriorX, anteriorY, px, py);
                anteriorX = px;
                anteriorY = py;
            }
            String etiqueta = "U(0,1)";
            if (!uniforme) {
                etiqueta = "lambda=" + tasas[j];
            }
            g.drawString(etiqueta, izquierda + j * 300, 610);
        }
        g.setColor(Color.BLACK);
        g.drawString("Rectangulos: densidad de la muestra. Lineas: densidad teorica.", izquierda, 645);
        g.dispose();
        ImageIO.write(imagen, "png", archivo.toFile());
    }

    public static void guardar(Experimento.Resultado resultado, Path carpeta) throws IOException {
        dibujar(carpeta.resolve("uniforme.png"), "Distribucion uniforme U(0,1)",
                 new double[][] {resultado.uniformes()}, new double[] {1}, 1, true);
        double limiteComparacion = 0;
        for (int i = 0; i < Experimento.TASAS.length; i++) {
            double[] muestra = resultado.exponenciales()[i];
            double limite = maximo(muestra);
            limiteComparacion = Math.max(limiteComparacion, limite);
            dibujar(carpeta.resolve("exponencial_" + Experimento.TASAS[i] + ".png"),
                    "Exponencial, lambda=" + Experimento.TASAS[i], new double[][] {muestra},
                    new double[] {Experimento.TASAS[i]}, limite, false);
        }
        dibujar(carpeta.resolve("comparacion_tasas.png"), "Comparacion de tasas",
                resultado.exponenciales(), Experimento.TASAS, limiteComparacion, false);
    }
}
