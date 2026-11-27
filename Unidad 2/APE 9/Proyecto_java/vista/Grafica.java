package vista;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import modelo.Simulacion.Resultado;

public class Grafica {
    private static void ejes(Graphics2D g, int izquierda, String titulo, String vertical) {
        g.setColor(Color.BLACK);
        g.drawString(titulo, izquierda, 60);
        g.drawRect(izquierda, 90, 460, 350);
        g.drawString("0", izquierda-10, 460);
        g.drawString("1", izquierda+450, 460);
        g.drawString("X", izquierda+225, 480);
        g.drawString(vertical, izquierda, 80);
    }
    public static void guardar(Resultado r, Path carpeta) throws IOException {
        BufferedImage imagen = new BufferedImage(1200, 550, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = imagen.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, 1200, 550);
        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 18));
        g.drawString("f(x)=" + r.distribucion().constante() + "x^" + r.distribucion().potencia()
            + ", N=" + r.cantidad() + ", eficiencia=" + String.format(java.util.Locale.US, "%.2f%%", r.eficiencia()), 60, 30);
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        ejes(g, 60, "Aceptacion y rechazo", "U (0 a 1)");
        ejes(g, 660, "Histograma de aceptados y densidad teorica", "Densidad");
        int[] frecuencias = new int[40];
        for (int i = 0; i < r.cantidad(); i++) {
            g.setColor(new Color(220, 80, 55, 90));
            if (r.aceptados()[i]) {
                g.setColor(new Color(30, 145, 85, 90));
                int bin = Math.min((int)(r.candidatos()[i]*40), 39);
                frecuencias[bin]++;
            }
            g.fillOval(60+(int)(r.candidatos()[i]*460), 440-(int)(r.uniformes()[i]*350), 3, 3);
        }
        double ymax = r.distribucion().constante();
        double[] densidades = new double[40];
        if (r.totalAceptados() > 0) {
            for (int i = 0; i < 40; i++) {
                densidades[i] = frecuencias[i] * 40.0 / r.totalAceptados();
                ymax = Math.max(ymax, densidades[i]);
            }
        }
        ymax *= 1.1;
        g.setColor(new Color(90, 145, 190));
        for (int i = 0; i < 40; i++) {
            int h = (int)(densidades[i]/ymax*350);
            int x = 660+i*460/40;
            int ancho = (i+1)*460/40-i*460/40;
            g.fillRect(x, 440-h, ancho, h);
        }
        for (int i = 0; i <= 4; i++) {
            g.setColor(Color.BLACK);
            g.drawString(String.format(java.util.Locale.US, "%.2f", ymax*i/4), 615, 445-i*350/4);
        }
        g.setStroke(new BasicStroke(2));
        for (int i = 1; i <= 460; i++) {
            double x0 = (i-1)/460.0;
            double x1 = i/460.0;
            g.setColor(Color.BLACK);
            g.drawLine(60+i-1,440-(int)(r.distribucion().probabilidadAceptacion(x0)*350),
                       60+i,440-(int)(r.distribucion().probabilidadAceptacion(x1)*350));
            g.setColor(new Color(160, 30, 30));
            g.drawLine(660+i-1,440-(int)(r.distribucion().densidad(x0)/ymax*350),
                       660+i,440-(int)(r.distribucion().densidad(x1)/ymax*350));
        }
        g.setColor(Color.BLACK);
        g.drawString("Verde: aceptados. Rojo: rechazados. Negro: U=X^p.", 60, 520);
        g.drawString("Barras: muestra aceptada. Rojo: densidad teorica.", 660, 520);
        if (r.totalAceptados() == 0) { g.drawString("No hubo candidatos aceptados", 720, 250); }
        g.dispose();
        ImageIO.write(imagen, "png", carpeta.resolve(Exportacion.nombre(r)+".png").toFile());
    }
}
