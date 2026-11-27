package vista;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import modelo.Simulacion.Resultado;

public class Exportacion {
    public static String nombre(Resultado r) {
        return "potencia_" + r.distribucion().potencia() + "_N_" + r.cantidad();
    }
    public static void guardarMuestra(Resultado r, Path carpeta) throws IOException {
        try (BufferedWriter archivo = Files.newBufferedWriter(carpeta.resolve(nombre(r) + ".csv"), StandardCharsets.UTF_8)) {
            archivo.write("indice,x,u,aceptado\n");
            for (int i = 0; i < r.cantidad(); i++) {
                int aceptado = 0;
                if (r.aceptados()[i]) { aceptado = 1; }
                archivo.write((i+1) + "," + r.candidatos()[i] + "," + r.uniformes()[i] + "," + aceptado + "\n");
            }
        }
    }
    public static void guardarResumen(List<Resultado> resultados, Path carpeta, long semilla) throws IOException {
        try (BufferedWriter archivo = Files.newBufferedWriter(carpeta.resolve("resumen.csv"), StandardCharsets.UTF_8)) {
            archivo.write("potencia,M,candidatos,aceptados,rechazados,eficiencia_porcentaje,teorica_porcentaje,diferencia_puntos_porcentuales\n");
            for (Resultado r : resultados) {
                double teorica = 100.0 / r.distribucion().constante();
                archivo.write(r.distribucion().potencia() + "," + r.distribucion().constante() + "," + r.cantidad()
                    + "," + r.totalAceptados() + "," + (r.cantidad()-r.totalAceptados()) + "," + r.eficiencia()
                    + "," + teorica + "," + Math.abs(r.eficiencia()-teorica) + "\n");
            }
        }
        Files.writeString(carpeta.resolve("parametros.txt"), "Semilla=" + semilla
            + "\ng(x)=1 en [0,1]\nM=2 para f(x)=2x; M=3 para f(x)=3x^2\nCada escenario reinicia la semilla. N cuenta candidatos, no aceptados.\n", StandardCharsets.UTF_8);
    }
}
