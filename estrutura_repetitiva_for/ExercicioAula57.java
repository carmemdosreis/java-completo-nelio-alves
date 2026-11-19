/*Fazer um programa que lê um número inteiro N e depois N números inteiros. 
Ao final, mostra a soma dos N números lidos */

package estrutura_repetitiva_for;

import java.util.Scanner;

public class ExercicioAula57 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x, y, z, w, soma = 0;

        System.out.println("Digite um nº inteiro:");
        int repeticao = sc.nextInt();

        for (x = 1; x <= repeticao; x += 1) {
            System.out.println("Digite um nº inteiro:");
            y = sc.nextInt();
            soma += y;
        }

        System.out.printf("A soma dos inteiros digitados resulta: %d", soma);
        sc.close();
    }

}