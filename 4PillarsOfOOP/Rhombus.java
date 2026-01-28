public class Rhombus extends Quadrilateral { //Inheritance
    double diagonal1, diagonal2;

    public Rhombus(double side, double d1, double d2) {
        super(side, side, side, side);
        diagonal1 = d1;
        diagonal2 = d2;
    }

    @Override //Polymorphism
    public double area() {
        return (diagonal1 * diagonal2) / 2;
    }

    @Override
    public String toString() {
        return "Rhombus | Side: " + side1 +
               ", Diagonals: " + diagonal1 + ", " + diagonal2 +
               ", Area: " + area() + ", Perimeter: " + perimeter();
    }
}