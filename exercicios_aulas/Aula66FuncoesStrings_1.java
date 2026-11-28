package exercicios_aulas;

import java.util.Scanner;

public class Aula66FuncoesStrings_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String original = "Carmem como é que é aí?";
        String original_especo = "    -Carmem como é que é aí?";

        String s1 = original.toUpperCase();
        String s2 = original.toLowerCase();
        String s3 = original.substring(2); // criar uma nova string pegando o original a partir do caracter 2(excluindo)
        String s4 = original.substring(2, 10); // vai cortar a partir do caracter 2 até caracter 10
        String s5 = original.replace('a', 'A');
        System.out.println("escrever uma sequência:");
        String s6 = sc.nextLine();
        String s7 = s6.replace(s6, "não quero escrever o que escreveste :[3]");

        System.out.println(original);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(original_especo.trim()); // este removerá os espeços existemtes do inicio da string
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        System.out.println(s6);
        System.out.println(s7);
    }
}