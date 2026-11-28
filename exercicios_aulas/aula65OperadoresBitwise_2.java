/*testar bists, usando máscaras */

package exercicios_aulas;

import java.util.Scanner;

public class aula65OperadoresBitwise_2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número:");
        int n = sc.nextInt();
        int mascara = 32;

        if ((n & mascara) != 0) {
            System.out.println("6Th bit is true!");
        } else {
            System.out.println("6Th bit is false!");
        }

        sc.close();

    }

}
