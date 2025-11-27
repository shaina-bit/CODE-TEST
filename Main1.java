class Product {
    int productId;

    // Parent constructor
    Product(int productId) {
        this.productId = productId;
    }

    void showDetails() {
        System.out.println("Product ID: " + productId);
    }
}

class Electronics extends Product {
    int warranty;

    // Child constructor calling parent using super()
    Electronics(int productId, int warranty) {
        super(productId); // call to parent constructor
        this.warranty = warranty;
    }

    // Overriding showDetails()
    @Override
    void showDetails() {
        super.showDetails();  // calling parent’s method
        System.out.println("Warranty: " + warranty + " years");
    }
}

public class Main1 {
    public static void main(String[] args) {
        Electronics e = new Electronics(111, 3);
        e.showDetails();
    }
}
