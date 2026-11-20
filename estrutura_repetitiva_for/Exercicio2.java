/*
Exrcicio 2:

 
Leia um valor inteiro N. Este valor será a quantidade de valores inteiros X que serão lidos em seguida. 
Mostre quantos destes valores X estão dentro do intervalo [10,20] e quantos estão fora do intervalo, mostrando 
essas informações conforme exemplo (use a palavra "in" para dentro do intervalo, e "out" para fora do intervalo). 

*/

package estrutura_repetitiva_for;

import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor inteiro N:");
        int N = sc.nextInt();
        int i = 1, in = 0, out = 0;
        int valores_digitados;

        for (i = 1; i <= N; i++) {

            System.out.println("Digite um número:");
            valores_digitados = sc.nextInt();

            if (valores_digitados >= 10 && valores_digitados <= 20) {
                in += 1;
            } else {
                out += 1;
            }
        }

        System.out.printf("%d in%n%d out", in, out);
        sc.close();
    }
}
