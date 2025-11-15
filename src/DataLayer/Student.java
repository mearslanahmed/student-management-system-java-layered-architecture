package DataLayer;

/**
 * Student class represents a student entity with id, name, and major.
 */
public class Student {
    private String id;
    private String name;
    private String major;

    public Student(String id, String name, String major) {
        this.id = id.trim();
        this.name = name.trim();
        this.major = major.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Major: %s", id, name, major);
    }
}
