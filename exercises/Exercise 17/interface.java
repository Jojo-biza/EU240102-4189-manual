interface Printable {
    void print();
}

class Book implements Printable {
    @Override
    public void print() {
        System.out.println("Printing Book contents...");
    }
}

class Document implements Printable {
    @Override
    public void print() {
        System.out.println("Printing Document metadata...");
    }
}

// 2. Multiple Interfaces & 3. Default Method
interface Drawable {
    void draw();
    
    // Default method added seamlessly
    default void reset() {
        System.out.println("Resetting to default template position.");
    }
}

interface Movable {
    void move();
}

class GraphicObject implements Drawable, Movable {
    @Override
    public void draw() { System.out.println("Drawing object."); }

    @Override
    public void move() { System.out.println("Moving object coordinates."); }
}

// 4. Comparable Interface implementation
class Item implements Comparable<Item> {
    String name;
    int price;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public int compareTo(Item other) {
        return Integer.compare(this.price, other.price); // Sorting by price field
    }
}