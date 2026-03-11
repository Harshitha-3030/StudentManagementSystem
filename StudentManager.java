import java.util.ArrayList;

class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully!");
    }

    void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }

    Student searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        return null;
    }

    void deleteStudent(int id) {
        Student s = searchStudent(id);
        if (s != null) {
            students.remove(s);
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }

    void updateMarks(int id, double newMarks) {
        Student s = searchStudent(id);
        if (s != null) {
            s.marks = newMarks;
            System.out.println("Marks updated.");
        } else {
            System.out.println("Student not found.");
        }
    }
}