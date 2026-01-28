public class Square extends Rectangle {//Inheritance

    public Square(double side) {
        super(side, side);
    }

    @Override //Polymorphism
    public String toString() {
        return "Square | Side: " + side1 +
               ", Area: " + area() + ", Perimeter: " + perimeter();
    }
}