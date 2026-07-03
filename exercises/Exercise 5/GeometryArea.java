public class GeometryArea {
    public static void main(String[] args) {
        System.out.println("Area of Circle (r=5): " + calculateArea(5.0));
        System.out.println("Area of Rectangle (5x10): " + calculateArea(5.0, 10.0));
    }

    // Overloaded method for Circle area
    public static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }

    // Overloaded method for Rectangle area
    public static double calculateArea(double width, double height) {
        return width * height;
    }
}