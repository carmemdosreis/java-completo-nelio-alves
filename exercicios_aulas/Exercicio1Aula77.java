package exercicios_aulas;

import java.util.Scanner;
import java.util.Locale;
import exercicios_aulas.entities.Retangle77;

public class Exercicio1Aula77 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Retangle77 retangulo = new Retangle77();

        System.out.println("Enter retangle width and height:");
        retangulo.largura = sc.nextDouble();
        retangulo.altura = sc.nextDouble();

        System.out.printf("AREA = %.2f%nPERIMETER = %.2f%nDIAGONAL = %.2f", retangulo.area(), retangulo.perimetro(),
                retangulo.diagonal());

        sc.close();
    }
}
