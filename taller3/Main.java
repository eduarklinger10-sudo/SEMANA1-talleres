public class Main {
    public static void main(String[] args) {
        // Crear tres productos
        Product p1 = new Product("KitKat", 2500, 150);
        Product p2 = new Product("Leche Alpina 1L", 4200, 80);
        Product p3 = new Product("Pan Bimbo Integral", 6500, 45);

        // Mostrar información de cada producto
        p1.showInfo();
        p2.showInfo();
        p3.showInfo();
    }
}
