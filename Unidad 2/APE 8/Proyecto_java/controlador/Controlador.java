package controlador;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import modelo.Experimento;
import vista.Exportacion;
import vista.Grafica;

public class Controlador {
    public static Experimento.Resultado ejecutar(int cantidad, long semilla, Path destino) throws IOException {
        Experimento.Resultado resultado = Experimento.simular(cantidad, semilla);
        Files.createDirectories(destino);
        Exportacion.guardar(resultado, destino, semilla);
        Grafica.guardar(resultado, destino);
        return resultado;
    }
}
