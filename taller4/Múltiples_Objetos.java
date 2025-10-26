public class Múltiples_Objetos {
    public static void main(String[] args) {
        Product p1 = new Product("KitKat", 2500, 150);
        Product p2 = new Product("Milk Duds", 2200, 80);
        Product p3 = new Product("Pan Bimbo Integral", 6500, 45);
        Product p4 = new Product("Whoppers", 12000, 60);
        Product p5 = new Product("Huevos AA x30", 18000, 35);

        System.out.println("=== INVENTARIO DE PRODUCTOS ===\n");

        p1.showInfo();
        p2.showInfo();
        p3.showInfo();
        p4.showInfo();
        p5.showInfo();
    }
}
