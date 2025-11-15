package DataLayer;

import java.util.ArrayList;
import java.util.List;

/**
 * Repository manages storage of Student objects.
 * This is the only class in Data Layer. Management layer will use it.
 */
public class Repository {
    private List<Student> students;

    public Repository() {
        students = new ArrayList<>();
        // Optional: pre-populate with sample data for testing
        // students.add(new Student("101", "Ali Khan", "CS"));
    }

    public boolean addStudent(Student s) {
        // Prevent duplicate IDs
        if (findById(s.getId()) != null) {
            return false;
        }
        students.add(s);
        return true;
    }

    public Student findById(String id) {
        if (id == null) return null;
        String key = id.trim();
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(key)) {
                return s;
            }
        }
        return null;
    }

    public List<Student> findByName(String name) {
        List<Student> result = new ArrayList<>();
        if (name == null) return result;
        String key = name.trim().toLowerCase();
        for (Student s : students) {
            if (s.getName().toLowerCase().contains(key)) {
                result.add(s);
            }
        }
        return result;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // return a copy
    }
}
