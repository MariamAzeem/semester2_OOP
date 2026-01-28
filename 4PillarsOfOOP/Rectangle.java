public class Rectangle extends Quadrilateral { //Inheritance
    double length, width;

    public Rectangle(double length, double width) {
        super(length, width, length, width);
        this.length = length;
        this.width = width;
    }

    @Override //Polymorphism
    public double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle | Length: " + length + ", Width: " + width +
               ", Area: " + area() + ", Perimeter: " + perimeter();
    }
}