package controlador;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import modelo.MonteCarlo;
import modelo.MonteCarlo.Resultado;
import vista.Exportacion;
import vista.Grafica;

public final class Controlador {
    public static List<Resultado> ejecutar(long semilla, Path carpeta) throws IOException {
        List<Resultado> resultados = MonteCarlo.simular(semilla);
        Files.createDirectories(carpeta);
        Exportacion.guardarCsv(resultados, semilla, carpeta);
        Grafica.guardar(resultados, carpeta);
        return resultados;
    }
}
