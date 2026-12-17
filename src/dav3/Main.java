package dav3;

public class Main {
    public static void main(String[] args) {

        Milk milk = new Milk(4.5, "25.12.2026", 1);
        Cake cake = new Cake(15, "30.12.2026", 500);
        Sandwich sandwich = new Sandwich(8, "20.12.2026", 15);

        Product[] products = {milk, cake, sandwich};

        Shop shop = new Shop(products);

        System.out.println("Shop products: ");

        for (int i = 0; i < shop.getProducts().length; i++) {

            Product product = shop.getProducts()[i];

            System.out.println("\nპროდუქტი " + (i + 1));
            System.out.println("ფასი: " + product.getPrice());
            System.out.println("ვადა: " +
                    product.getExpirationDate());
        }
    }
}
