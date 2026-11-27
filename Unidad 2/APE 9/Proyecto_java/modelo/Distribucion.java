package modelo;

public class Distribucion {
    private final int potencia;
    public Distribucion(int potencia) {
        if (potencia != 1 && potencia != 2) {
            throw new IllegalArgumentException("La potencia debe ser 1 o 2.");
        }
        this.potencia = potencia;
    }
    public int potencia() { return potencia; }
    public int constante() { return potencia + 1; }
    public double densidad(double x) {
        if (x < 0 || x > 1) { return 0; }
        return constante() * Math.pow(x, potencia);
    }
    public double probabilidadAceptacion(double x) {
        // g(x)=1 y M=potencia+1: f(x)/(M*g(x)) = x^potencia.
        return Math.pow(x, potencia);
    }
}
