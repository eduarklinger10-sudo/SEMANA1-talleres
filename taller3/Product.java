public class Product {
    // Atributos
    String name;
    double price;
    int stock;

    // Constructor
    public Product(String name, double price, int stock) {
        this.name = name;   
        this.price = price;
        this.stock = stock;
    }

    // Método para mostrar información del producto
    public void showInfo() {
        System.out.println("Producto: " + name);
        System.out.println("Precio: $" + price);
        System.out.println("Stock: " + stock + " unidades");
        System.out.println("-------------------------------");
    }
}


