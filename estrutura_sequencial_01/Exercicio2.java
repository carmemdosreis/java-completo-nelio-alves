/*Exercício 2:
Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área deste círculo com quatro
casas decimais conforme exemplos.
Fórmula da área: area = π . raio^2
Considere o valor de π = 3.14159

*/

package estrutura_sequencial_01;

import java.util.Scanner;
import java.util.Locale;

public class Exercicio2 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Scanner x = new Scanner(System.in);
        double raio, area;
        final double Pi = 3.14159;

        System.out.printf("Calcular área de circulo.%nDigite a raio de um círculo:");

        raio = x.nextDouble();
        area = Pi * (Math.pow(raio, 2));

        System.out.printf("O valor da área deste circulo é = %.4f", area);

        x.close();

    }

}
