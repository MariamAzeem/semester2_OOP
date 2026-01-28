import java.util.ArrayList;
public class University{
    String name;
    ArrayList <Department> departments = new ArrayList <Department>();
    ArrayList <Professor> professors = new ArrayList <Professor>();

    public University(String name) {
        this.name = name;
    }
    
public University(String name, String[] deptList){
    this.name = name;
    for (int i = 0; i < deptList.length; i++) {
        Department temp = new Department(deptList[i]);
        temp.uName = this;
        departments.add(temp);
    }
}

    public void addDept(Department D) {
        departments.add(D);
        D.uName = this;
    }

    public Department getDept(String name) {
        for(int i=0; i<departments.size(); i++){
            if(departments.get(i).name.equals(name)){
                 return departments.get(i);
            }
        }
        return null;
    }

    public void addprof(Professor P) {
        professors.add(P);
        P.uName = this;
    }

    public Professor getProf(String name) {
        for(int i=0; i<professors.size(); i++) {
            if(professors.get(i).name.equals(name)) {
                 return professors.get(i);
            }
        }
        return null;
    }

    public void enrollStudent(Department D , Student S) {
        S.dName = D;
        S.uName = this;
        D.students.add(S);
    }

    public String toString() {
        String result = "===== University: " + name + " =====\n";
    
        // Print Departments and Students
        result += "\nDepartments:\n";
        for (Department d : departments) {
            result += d.toString() + "\n";
    
            if (d.students.size() > 0) {
                result += "  Students:\n";
                for (Student s : d.students) {
                    result += "    - " + s.toString() + "\n";
                }
            } else {
                result += "  No students enrolled.\n";
            }
        }
    
        // Print Professors
        result += "\nProfessors:\n";
        if (professors.size() > 0) {
            for (Professor p : professors) {
                result += "  - " + p.toString() + "\n";
            }
        } else {
            result += "  No professors added.\n";
        }
    
        return result;
    }
}