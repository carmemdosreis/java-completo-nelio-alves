/*
Exercicio 1:

Escreva um programa que repita a leitura de uma senha até que ela seja válida. Para cada leitura de senha
incorreta informada, escrever a mensagem "Senha Invalida". Quando a senha for informada corretamente deve ser
impressa a mensagem "Acesso Permitido" e o algoritmo encerrado. Considere que a senha correta é o valor 2002

*/

package estrutura_repetitiva_while;

import java.util.Scanner;

public class Exercicio1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int senha = 2002;

        System.out.println("Digite a senha de acesso:");
        int x = sc.nextInt();

        while (x != senha) {
            System.out.println("Senha Invalida");
            x = sc.nextInt();
        }
        System.out.println("Acesso Permitido");

        sc.close();
    }
}
