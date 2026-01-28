public class Main {
    public static void main(String[] args) {
        University uni = new University("MUET", new String[]{"CS", "SW"});
        uni.enrollStudent(uni.getDept("SW"), new Student("Mariam", 25));
        uni.addprof(new Professor("Dr. Mohsin", "OOP"));
        System.out.println(uni);
       
    }
}