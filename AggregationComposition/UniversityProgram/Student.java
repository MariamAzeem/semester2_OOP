public class Student {
    String name;
    int rollNo;
    University uName;
    Department dName;

    public Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    public String toString() {
        return "Student: " + name + 
               ", Roll No: " + rollNo + 
               ", Dept: " + (dName != null ? dName.name : "None") +
               ", Uni: " + (uName != null ? uName.name : "None");
    }
}