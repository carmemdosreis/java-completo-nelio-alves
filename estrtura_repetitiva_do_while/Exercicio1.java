
/*

Problema exemplo:

Fazer um programa para ler uma temperatura em Celsius e mostrar
o equivalente em Fahrenheit.

Perguntar se o usuário deseja repetir (s/n).
Caso o usuário digite "s", repetir o programa.

Fórmula:
F = (9 * C / 5) + 32

*/
package estrtura_repetitiva_do_while;

import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        char resposta;
        Scanner sc = new Scanner(System.in);

        do {

            System.out.println("Digite a temperatura em celsius: ");
            Double temp_celsius = sc.nextDouble();
            Double fahrenheit = ((9 * temp_celsius) / 5) + 32;
            System.out.printf("Equivalente em Fahrenheit: %.1f%n", fahrenheit);

            System.out.println("Deseja repetir (s/n)?");
            resposta = sc.next().charAt(0);

        } while (resposta == 's');

        sc.close();

    }

}
