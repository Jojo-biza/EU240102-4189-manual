class Vehicle {
    String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    public void start() {
        System.out.println("The vehicle is starting.");
    }
}

class Car extends Vehicle {
    int doors;

    public Car(String brand, int doors) {
        super(brand); // Constructor chaining
        this.doors = doors;
    }

    @Override
    public void start() {
        System.out.println("The car revs its engine.");
    }
}

class Bicycle extends Vehicle {
    boolean hasBasket;

    public Bicycle(String brand, boolean hasBasket) {
        super(brand); // Constructor chaining
        this.hasBasket = hasBasket;
    }

    @Override
    public void start() {
        System.out.println("The bicycle starts moving as you pedal.");
    }
}
