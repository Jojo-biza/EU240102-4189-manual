import java.util.ArrayList;
import java.util.List;

class ManagedStudent {
    private String name;
    private int id;

    public ManagedStudent(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name;
    }
}

public class StudentManager {
    private List<ManagedStudent> studentList = new ArrayList<>();

    public void addStudent(ManagedStudent student) {
        studentList.add(student);
    }

    public void printAllStudents() {
        for (ManagedStudent s : studentList) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.addStudent(new ManagedStudent("Alice", 101));
        manager.addStudent(new ManagedStudent("Bob", 102));
        
        manager.printAllStudents();
    }
}