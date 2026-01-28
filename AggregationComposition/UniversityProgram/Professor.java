public class Professor {
    String name;
    String subject;
    University uName;

    public Professor(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    public String toString() {
        return "Professor: " + name + 
               ", Subject: " + subject +
               ", Uni: " + (uName != null ? uName.name : "None");
    }
}