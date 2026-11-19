/*

Fazer um programa que lê números inteiros até que um zero seja lido. 
Ao final mostra a soma dos números lidos

*/

package estrutura_repetitiva_while;

import java.util.Scanner;

public class ExercicioAula50 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número:");
        int x = sc.nextInt();
        int soma = 0;

        while (x != 0) {
            soma += x;
            x = sc.nextInt();
            System.out.println(soma);

        }

        System.out.printf("A soma todal dos nºs digitados é = %d", soma);

        sc.close();
    }

}
