package exercicios_aulas;

import java.util.Locale;
import java.util.Scanner;

import exercicios_aulas.entities.TriangleAula72;

public class ProgramAula72 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        TriangleAula72 x, y;
        x = new TriangleAula72();
        y = new TriangleAula72();

        System.out.println("Enter the measures if triangle X: ");
        x.a = sc.nextDouble();
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();

        System.out.println("Enter the measures if triangle Y: ");
        y.a = sc.nextDouble();
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        double areaX = x.area(x.a, x.b, x.c);
        double areaY = y.area(y.a, y.b, y.c);
        
        System.out.printf("Tringle X area: %.4f%n", areaX);
        System.out.printf("Tringle Y area: %.4f%n", areaY);

        if (areaX > areaY) {
            System.out.println("Larger area X");
        } else {
            System.out.println("Larger area Y");
        }

        sc.close();
    }
}
