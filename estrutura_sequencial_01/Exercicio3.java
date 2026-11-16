/*

Exercício 3:
Fazer um programa para ler quatro valores inteiros A, B, C e D. A seguir, calcule e mostre a diferença do produto
de A e B pelo produto de C e D segundo a fórmula: DIFERENCA = (A * B - C * D).

*/
package estrutura_sequencial_01;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A, B, C, D, diferenca;

        System.out.println("Calcular a diferença de produto de A e B pelo produto de C e D.");

        System.out.println("Introduza o 1º nº:");
        A = sc.nextInt();

        System.out.println("Introduza o 2º nº:");
        B = sc.nextInt();

        System.out.println("Introduza o 3º nº:");
        C = sc.nextInt();

        System.out.println("Introduza o 4º nº:");
        D = sc.nextInt();

        diferenca = (A * B - C * D);

        System.out.printf("Calcular a diferença de produto dos valores apresentados é = %d", diferenca);

        sc.close();
    }

}
