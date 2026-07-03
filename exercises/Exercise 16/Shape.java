abstract class Shape {
    public abstract double area();
}

class CircleShape extends Shape {
    private double radius;
    public CircleShape(double radius) { this.radius = radius; }
    
    @Override
    public double area() { return Math.PI * radius * radius; }
}

class RectangleShape extends Shape {
    private double width, height;
    public RectangleShape(double w, double h) { this.width = w; this.height = h; }
    
    @Override
    public double area() { return width * height; }
}