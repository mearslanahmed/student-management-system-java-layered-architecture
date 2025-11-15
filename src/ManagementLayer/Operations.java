package ManagementLayer;

import java.util.List;

import DataLayer.Repository;
import DataLayer.Student;

/**
 * Operations class implements the main business functions.
 * This class is the only class in ManagementLayer and communicates only with DataLayer.Repository.
 */
public class Operations {
    private Repository repo;

    public Operations() {
        repo = new Repository();
    }

    // For tests or if UI wants to provide a repo instance:
    public Operations(Repository repo) {
        this.repo = repo;
    }

    public boolean addStudent(String id, String name, String major) {
        if (id == null || name == null || major == null) return false;
        id = id.trim();
        name = name.trim();
        major = major.trim();
        if (id.isEmpty() || name.isEmpty() || major.isEmpty()) return false;
        Student s = new Student(id, name, major);
        return repo.addStudent(s);
    }

    public Student viewStudentById(String id) {
        return repo.findById(id);
    }

    public List<Student> searchStudentsByName(String name) {
        return repo.findByName(name);
    }

    public List<Student> viewAllStudents() {
        return repo.getAllStudents();
    }
}
