package vista;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import controlador.Controlador;
import modelo.MonteCarlo.Resultado;

public final class Main {
    public static void main(String[] args) {
        long semilla = 12345;
        Path salida = Path.of("resultados_java");
        try {
            for (int i = 0; i < args.length; i++) {
                if (args[i].equals("--help")) {
                    System.out.println("Uso: java -cp bin vista.Main [--semilla N] [--salida CARPETA]");
                    return;
                }
                if (i + 1 >= args.length || args[i + 1].startsWith("--")) {
                    throw new IllegalArgumentException("Falta un valor para " + args[i]);
                }
                String opcion = args[i];
                String valor = args[++i];
                switch (opcion) {
                    case "--semilla": semilla = Long.parseLong(valor); break;
                    case "--salida": salida = Path.of(valor); break;
                    default: throw new IllegalArgumentException("Opción desconocida: " + opcion);
                }
            }
            List<Resultado> resultados = Controlador.ejecutar(semilla, salida);
            System.out.println(" Puntos     Dentro      pi estimado   Error absoluto   Tiempo (s)");
            for (Resultado r : resultados) {
                System.out.printf(Locale.ROOT, "%8d %10d %15.8f %15.8f %12.6f%n",
                        r.puntos(), r.dentro(), r.estimacion(), r.error(), r.segundos());
            }
            System.out.println("Resultados guardados en " + salida);
        } catch (IllegalArgumentException | IOException error) {
            System.err.println("Error: " + error.getMessage());
            System.exit(1);
        }
    }
}
