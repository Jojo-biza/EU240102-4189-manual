abstract class AbstractShape {
    public abstract double getArea();
}

class RectangleShape extends AbstractShape {
    double width, height;

    public RectangleShape(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class TriangleShape extends AbstractShape {
    double base, height;

    public TriangleShape(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}