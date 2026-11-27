package controlador;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import modelo.Distribucion;
import modelo.Simulacion;
import modelo.Simulacion.Resultado;
import vista.Exportacion;
import vista.Grafica;

public class Controlador {
    public static List<Resultado> ejecutar(long semilla, Path carpeta) throws IOException {
        List<Resultado> resultados = new ArrayList<>();
        for (int potencia : new int[] {1,2}) {
            for (int cantidad : new int[] {1000,5000,10000}) {
                resultados.add(Simulacion.simular(cantidad, semilla, new Distribucion(potencia)));
            }
        }
        Files.createDirectories(carpeta);
        for (Resultado r : resultados) {
            Exportacion.guardarMuestra(r, carpeta);
            Grafica.guardar(r, carpeta);
        }
        Exportacion.guardarResumen(resultados, carpeta, semilla);
        return resultados;
    }
}
