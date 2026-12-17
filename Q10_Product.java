class Product {
    int productId;
    String name;
    double price;
    static double taxPercentage = 18.0;

    Product(int id, String n, double p) {
        productId = id;
        name = n;
        price = p;
    }

    static void changeTax(double tax) {
        taxPercentage = tax;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Final Price: Rs. "
                + calculateFinalPrice(price));
        System.out.println();
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 2000);

        System.out.println("Before Tax Revision (18%):");
        p1.display();
        p2.display();
        p3.display();

        changeTax(12.0);

        System.out.println("After Tax Revision (12%):");
        p1.display();
        p2.display();
        p3.display();
    }
}
