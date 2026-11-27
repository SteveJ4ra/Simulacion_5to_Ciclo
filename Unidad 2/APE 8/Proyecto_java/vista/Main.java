package vista;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import controlador.Controlador;
import modelo.Experimento;
import modelo.Estadistica.Resumen;

public class Main {
    public static void main(String[] args) {
        int cantidad = 10000;
        long semilla = 12345;
        Path destino = Path.of("resultados_java");
        try {
            for (int i = 0; i < args.length; i++) {
                if (args[i].equals("--help")) {
                    System.out.println("java -cp bin vista.Main [--cantidad 10000] [--semilla 12345] [--salida carpeta]");
                    return;
                }
                if (i + 1 >= args.length) {
                    throw new IllegalArgumentException("Falta el valor de " + args[i]);
                }
                switch (args[i]) {
                    case "--cantidad": cantidad = Integer.parseInt(args[++i]); break;
                    case "--semilla": semilla = Long.parseLong(args[++i]); break;
                    case "--salida": destino = Path.of(args[++i]); break;
                    default: throw new IllegalArgumentException("Opcion desconocida: " + args[i]);
                }
            }
            Experimento.Resultado resultado = Controlador.ejecutar(cantidad, semilla, destino);
            System.out.println("Datos generados por muestra: " + cantidad + ". Semilla: " + semilla);
            System.out.println("Primeros 10 valores (U y X con lambda=0.5):");
            for (int i = 0; i < Math.min(10, cantidad); i++) {
                System.out.printf(Locale.US, "U=%.8f  X=%.8f%n", resultado.uniformes()[i], resultado.exponenciales()[0][i]);
            }
            System.out.println("Distribucion lambda media_teorica media_muestra var_teorica var_muestra error_media(%) error_var(%)");
            for (Resumen r : resultado.resumenes()) {
                System.out.printf(Locale.US, "%12s %5s %.6f %.6f %.6f %.6f %.4f %.4f%n",
                        r.distribucion(), r.tasa(), r.mediaTeorica(), r.media(), r.varianzaTeorica(),
                        r.varianza(), r.errorMedia(), r.errorVarianza());
            }
            System.out.println("CSV y graficas guardados en: " + destino.toAbsolutePath());
        } catch (IllegalArgumentException | IOException | SecurityException error) {
            System.err.println("No se pudo ejecutar: " + error.getMessage());
            System.exit(1);
        }
    }
}
