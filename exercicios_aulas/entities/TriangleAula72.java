package exercicios_aulas.entities;

public class TriangleAula72 {

    public double a;
    public double b;
    public double c;
    double aux;

    public double area(double a, double b, double c) {
        double p = (a + b + c) / 20.0;
        return aux = Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
