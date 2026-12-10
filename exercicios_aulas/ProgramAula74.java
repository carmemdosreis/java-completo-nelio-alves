package exercicios_aulas;

import exercicios_aulas.entities.Product;
import java.util.Locale;
import java.util.Scanner;
import java.util.jar.Attributes.Name;

public class ProgramAula74 {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product produto = new Product();

        System.out.println("Enter product data:");
        System.out.println("Name: ");
        produto.name = sc.nextLine();
        System.out.println("Price: ");
        produto.price = sc.nextDouble();
        System.out.println("Quantity in stock: ");
        produto.quantity = sc.nextInt();

        System.out.printf("Product data: %s%n", produto);

        System.out.println("Enter the number of products to be added in stock: ");
        produto.addProduct(sc.nextInt());
        System.out.printf("Updated data: %s%n", produto);

        System.out.println("Enter the number of products to be removed from stock: ");
        produto.removerProduct(sc.nextInt());
        System.out.printf("Updated data: %s%n", produto);

        sc.close();

    }
}
