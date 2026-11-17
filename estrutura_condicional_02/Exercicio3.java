/*

Exercício 3:

Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem "Sao Multiplos" ou "Nao sao
Multiplos", indicando se os valores lidos são múltiplos entre si. Atenção: os números devem poder ser digitados em
ordem crescente ou decrescente.

*/

package estrutura_condicional_02;

import java.util.Scanner;

public class Exercicio3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x, y;

        System.out.println(
                "Vamos verificar se dois números são múltiplos entre si. Atenção: os números devem poder ser digitados em ordem crescente ou decrescente.");

        System.out.println("Digite o 1º número");
        x = sc.nextInt();

        System.out.println("Digite o 2º número");
        y = sc.nextInt();

        if ((y % x) == 0 || (x % y) == 0) {
            System.out.println("Sao Multiplos");
        } else {
            System.out.println("Nao sao Multiplos");
        }

        sc.close();
    }

}
