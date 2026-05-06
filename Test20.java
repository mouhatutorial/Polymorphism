class Product {
    double price;

    Product(double price) {
        this.price = price;
    }

    double calculateDiscount() {
        return 0; // default (no discount)
    }
}

// Electronics subclass (10% discount)
class Electronics extends Product {

    Electronics(double price) {
        super(price);
    }

    double calculateDiscount() {
        return price * 0.10;
    }
}

// Clothing subclass (20% discount)
class Clothing extends Product {

    Clothing(double price) {
        super(price);
    }

    double calculateDiscount() {
        return price * 0.20;
    }
}

// Grocery subclass (5% discount)
class Grocery extends Product {

    Grocery(double price) {
        super(price);
    }

    double calculateDiscount() {
        return price * 0.05;
    }
}

// Main class
public class Test20 {
    public static void main(String[] args) {

        Product p;

        // Electronics
        p = new Electronics(10000);
        System.out.println("Electronics Discount: " + p.calculateDiscount());

        // Clothing
        p = new Clothing(2000);
        System.out.println("Clothing Discount: " + p.calculateDiscount());

        // Grocery
        p = new Grocery(500);
        System.out.println("Grocery Discount: " + p.calculateDiscount());
    }
}