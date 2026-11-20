/*
Exercicio 1:

Leia um valor inteiro X (1 <= X <= 1000). Em seguida mostre os ímpares de 1 até X,
 um valor por linha, inclusive o 
X, se for o caso.

*/

package estrutura_repetitiva_for;

import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número X em que 1 <= X <= 1000):");
        int X = sc.nextInt();
        int y; // y = inicializador

        while (X < 1 || X > 1000) {
            System.out.println("Número inválido. Tente novamente:");
            X = sc.nextInt();
        }
        for (y = 1; y <= X; y += 1) {
            if (y % 2 != 0) {
                System.out.println(y);
            }
        }
    }
}
