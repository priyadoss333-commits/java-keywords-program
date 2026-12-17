class Vehicle {
    String registrationNumber;
    String type;
    static int totalVehicles = 0;

    Vehicle(String number, String t) {
        registrationNumber = number;
        type = t;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + type);
    }

    static void displayCount() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.type.equalsIgnoreCase(v2.type);
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN38AB1234", "Car");
        Vehicle v2 = new Vehicle("TN38CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN38EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();
        displayCount();

        System.out.println("Same Category (v1, v2): "
                + compareCategory(v1, v2));
        System.out.println("Same Category (v1, v3): "
                + compareCategory(v1, v3));
    }
}
