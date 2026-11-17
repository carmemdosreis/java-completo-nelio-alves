/*

Exercicio 6:
Fazer um programa para ler um valor inteiro de 1 a 7 representado um dia da semana
(sendo 1 = domingo, 2= segunda, e assim pior diante).
Escrevere na tela o dia da semana correpondente, conforme exemplos.

entrada: 1 
saída : Dia da semana : domingo

*/

package estrutura_condicional_02;

import java.util.Scanner;

public class Exercicio6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x;

        System.out.println("Digite um número:");
        x = sc.nextInt();

        switch (x) {
            case 1:
                System.out.println("Dia da semana : domingo");
                break;
            case 2:
                System.out.println("Dia da semana : segunda-feira");
                break;
            case 3:
                System.out.println("Dia da semana : terça-feira");
                break;
            case 4:
                System.out.println("Dia da semana : quarta-feira");
                break;
            case 5:
                System.out.println("Dia da semana : quinta-feira");
                break;
            case 6:
                System.out.println("Dia da semana : sexta-feira");
                break;
            case 7:
                System.out.println("Dia da semana : sábado");
                break;
            default:
                System.out.println("Dia de semna inválido");
                break;
        }

        sc.close();

    }

}