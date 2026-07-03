class PolymorphismDemo {
    // Polymorphic Method: Accepts a Shape parameter and calls getArea()
    public static void printArea(Shape shape) {
        System.out.println("Area: " + shape.getArea()); // Dynamic binding happens here
    }

    public static void main(String[] args) {
        // Polymorphic Array containing Circle and Rectangle instances
        Shape[] shapes = new Shape[2];
        shapes[0] = new Circle(5.0);
        shapes[1] = new Rectangle(4.0, 6.0);

        for (Shape s : shapes) {
            printArea(s);
        }
    }
}