class Car {
    private String model;
    private int speed;

    public Car(String model) {
        this.model = model;
        this.speed = 0; // Rest state
    }

    public void accelerate(int increment) {
        if (increment > 0) speed += increment;
    }

    public void brake(int decrement) {
        if (decrement > 0) {
            speed = Math.max(0, speed - decrement); // Prevent negative speed
        }
    }

    public int getSpeed() { return speed; }
    public String getModel() { return model; }
}