package exercicios_aulas.entities;

public class CurrencyConverter {

    public static final double imposto = 0.06;
    public static double dolarAComprar;
    public static double valorDolar;

    public static double convertido;

    public static void converterParaReais() {
        convertido = dolarAComprar * valorDolar;
    }

    public static double calculoImposto() {
        return convertido * imposto;
    }

    public static double valorPagar() {
        return convertido + calculoImposto();
    }

}
