/*
Exercicio 2:

Escreva um programa para ler as coordenadas (X,Y) de uma quantidade indeterminada de pontos no sistema
cartesiano. Para cada ponto escrever o quadrante a que ele pertence. O algoritmo será encerrado quando pelo
menos uma de duas coordenadas for NULA (nesta situação sem escrever mensagem alguma).

*/

package estrutura_repetitiva_while;

import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite as coordenadas X:");
        int x = sc.nextInt();
        System.out.println("Digite as coordenadas Y:");
        int y = sc.nextInt();

        while ((x == 0) || (y == 0)) {

            if (x > 0 && y > 0) {
                System.out.println("primeiro quadrante");
            } else if (x > 0 && y < 0) {
                System.out.println("quarto quadrante");
            } else if (x < 0 && y < 0) {
                System.out.println("terceiro quadrante");
            } else if (x < 0 && y > 0) {
                System.out.println("segundo quadrante");
            }
            System.out.println("Digite as coordenadas X:");
            x = sc.nextInt();
            System.out.println("Digite as coordenadas Y:");
            y = sc.nextInt();
        }

        sc.close();

    }

}
