/*
EXPRESSÃO CONDICIONAL TERNARIA 

Transformar esta expressão aqui numa ternária:

double preco = 34.5;
double desconto;

if(preco < 20.0){
    decsonto = preco *0.1;
}else{
    decsonto = preco * 0.05;
}


*/

package estrutura_condicional_02;

import java.util.Locale;

public class Exercicio7 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        double preco = 34.5;
        double desconto = (preco < 20.0) ? (preco * 0.1) : (preco * 0.5);

        System.out.printf("Tens o direito a um desconto de %.2f euros.", desconto);
    }

}
