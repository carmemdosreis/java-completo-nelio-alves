/*

Exrcicio 3:

Leia 1 valor inteiro N, que representa o número de casos de teste que vem a seguir. Cada caso de teste consiste 
de 3 valores reais, cada um deles com uma casa decimal. Apresente a média ponderada para cada um destes 
conjuntos de 3 valores, sendo que o primeiro valor tem peso 2, o segundo valor tem peso 3 e o terceiro valor tem 
peso 5. 

*/

package estrutura_repetitiva_for;

import java.util.Scanner;
import java.util.Locale;

public class Exercicio3 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor inteiro:");

        int i, N = sc.nextInt();
        Double media = 0.0;

        for (i = 1; i <= N; i++) {

            System.out.printf("caso: %d%n", i);
            Double A = 0.0, B = 0.0, C = 0.0;

            A = sc.nextDouble();
            B = sc.nextDouble();
            C = sc.nextDouble();

            media = (A * 2 + B * 3 + C * 5) / (2 + 3 + 5);

            System.out.printf("%.1f%n", media);
        }

        sc.close();
    }
}
