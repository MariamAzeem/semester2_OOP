public class Main {
    public static void main(String[] args) {

        Quadrilateral q1 = new Rectangle(10, 5);
        Quadrilateral q2 = new Square(6);
        Quadrilateral q3 = new Rhombus(7, 8, 6);

        System.out.println(q1);
        System.out.println(q2);
        System.out.println(q3);
    }
}