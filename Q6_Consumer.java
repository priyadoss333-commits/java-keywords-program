class Consumer {
    int consumerNumber;
    int units;
    static double pricePerUnit = 5.50;

    Consumer(int number, int u) {
        consumerNumber = number;
        units = u;
    }

    static void changeRate(double rate) {
        pricePerUnit = rate;
    }

    static double calculateBill(int units) {
        return units * pricePerUnit;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: Rs. " + calculateBill(units));
    }

    public static void main(String[] args) {
        Consumer c1 = new Consumer(101, 100);
        Consumer c2 = new Consumer(102, 200);

        System.out.println("Before Rate Change:");
        c1.display();
        c2.display();

        changeRate(7.00);

        System.out.println("\nAfter Rate Change:");
        c1.display();
        c2.display();
    }
}
