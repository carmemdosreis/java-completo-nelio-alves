package exercicios_aulas;

import exercicios_aulas.entities.CurrencyConverter;
import java.util.Scanner;
import java.util.Locale;

public class aula78Exercicio {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("What is the dollar price?");
        CurrencyConverter.valorDolar = sc.nextDouble();
        System.out.println("How many dollars will be bought?");
        CurrencyConverter.dolarAComprar = sc.nextDouble();

        CurrencyConverter.converterParaReais();

        System.out.println(CurrencyConverter.convertido);

        System.out.printf("Amout to be paid in reais = %.2f", CurrencyConverter.valorPagar());

    }

}
