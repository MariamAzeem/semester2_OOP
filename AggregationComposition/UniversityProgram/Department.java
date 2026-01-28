import java.util.ArrayList;

public class Department {
    String name;
    University uName; 
    ArrayList<Student> students = new ArrayList<Student>();

    public Department(String name) {
        this.name = name;
    }

    public String toString() {
        return "Department: " + name + " (" + uName.name + ")";
    }
}