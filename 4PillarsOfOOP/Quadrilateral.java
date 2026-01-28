public abstract class Quadrilateral { //Abstraction
    protected double side1, side2, side3, side4; //Encapsulation

    public Quadrilateral(double s1, double s2, double s3, double s4) {
        side1 = s1;
        side2 = s2;
        side3 = s3;
        side4 = s4;
    }

    public double perimeter() {
        return side1 + side2 + side3 + side4;
    }

    public double area() {
        return 0; // Generic quadrilateral has no fixed formula
    }

    public String toString() {
        return "Quadrilateral with sides: " + side1 + ", " + side2 + ", " + side3 + ", " + side4;
    }
}