package vista;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import controlador.Controlador;
import modelo.Simulacion.Resultado;

public class Main {
    public static void main(String[] args) {
        long semilla = 12345;
        Path carpeta = Path.of("resultados_java");
        try {
            for (int i = 0; i < args.length; i++) {
                if (args[i].equals("--help")) {
                    System.out.println("java -cp bin vista.Main [--semilla 12345] [--salida carpeta]");
                    return;
                }
                if (i+1 >= args.length) { throw new IllegalArgumentException("Falta el valor de " + args[i]); }
                switch (args[i]) {
                    case "--semilla": semilla = Long.parseLong(args[++i]); break;
                    case "--salida": carpeta = Path.of(args[++i]); break;
                    default: throw new IllegalArgumentException("Opcion desconocida: " + args[i]);
                }
            }
            var resultados = Controlador.ejecutar(semilla, carpeta);
            System.out.println("Semilla: " + semilla + ". Propuesta uniforme g(x)=1.");
            System.out.println("Potencia  M  Candidatos  Aceptados  Rechazados  Eficiencia(%)  Teorica(%)");
            for (Resultado r : resultados) {
                System.out.printf(Locale.US, "%8d %2d %11d %10d %11d %14.4f %11.4f%n",
                    r.distribucion().potencia(), r.distribucion().constante(), r.cantidad(), r.totalAceptados(),
                    r.cantidad()-r.totalAceptados(), r.eficiencia(), 100.0/r.distribucion().constante());
            }
            System.out.println("CSV y graficas guardados en: " + carpeta.toAbsolutePath());
        } catch (IllegalArgumentException | IOException | SecurityException error) {
            System.err.println("No se pudo ejecutar: " + error.getMessage());
            System.exit(1);
        }
    }
}
