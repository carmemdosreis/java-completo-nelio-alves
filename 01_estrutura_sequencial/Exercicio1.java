/* 
Exercício 1 - 

Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números com uma
mensagem explicativa, conforme exemplos.

*/

import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        int x, y;
        Scanner sc = new Scanner(System.in);

        System.out.println("Vamos  fazer a soma de dois números");

        System.out.println("Escreva o 1º valor:");
        x = sc.nextInt();

        System.out.println("Escreva o 2º valor:");
        y = sc.nextInt();

        System.out.printf("A soma dos dois valores é igual a %d:", x + y);

        sc.close();

    }

}
