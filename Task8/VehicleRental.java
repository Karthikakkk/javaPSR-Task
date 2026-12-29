class VehicleRental {
    String number;
    String name;
    double price;
    void display() {
        System.out.println(number + " " + name + " " + price);
    }
}
class Car extends VehicleRental {
    void display() {
        number = "TN45";
        name = "Car";
        price = 500000;
        System.out.println(number + " " + name + " " + price);
    }
}
class Main {
    public static void main(String[] args) {
        VehicleRental v = new Car();
        v.display();
    }
}
