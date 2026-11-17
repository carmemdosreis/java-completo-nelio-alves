/*

Exrcicio 4:

Leia a hora inicial e a hora final de um jogo. A seguir calcule a duração do jogo, sabendo que o mesmo pode
começar em um dia e terminar em outro, tendo uma duração mínima de 1 hora e máxima de 24 horas.

*/

package estrutura_condicional_02;

import java.util.Scanner;

public class Exercicio4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int max = 24, duracao;
        int inicio, fim;

        System.out.println("QUando iniciou o jogo?");
        inicio = sc.nextInt();

        System.out.println("QUando terminou o jogo?");
        fim = sc.nextInt();

        if ((fim <= inicio)) {
            duracao = (max + fim) - inicio;
            System.out.printf(" O JOGO DUROU %d HORAS", duracao);

        } else {
            duracao = fim - inicio;
            System.out.printf(" O JOGO DUROU %d HORAS", duracao);

        }

        sc.close();

    }

}
