package exercicios_aulas.entities;

public class Product {

    public String name;
    public double price;
    public int quantity;

    public double totalValorStock() {
        return price * quantity;
    }

    public void addProduct(int quantidade) {
        this.quantity += quantidade;
    }

    public void removerProduct(int quantidade) {
        this.quantity -= quantidade;
    }

    public String toString() {
        return name + ", $ " + String.format("%.2f", price) + ", " + quantity + " units, Total: $"
                + String.format("%.2f", totalValorStock());
    }
}
