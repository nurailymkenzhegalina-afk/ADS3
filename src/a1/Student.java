package a1;
import java.util.Objects;

public class Student {
    private int id;
    private String fullName;
    private int gradeLevel; // 1..12

    public Student() { }

    public Student(int id, String fullName, int gradeLevel) {
        this.id = id;
        this.fullName = fullName;
        this.gradeLevel = gradeLevel;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public int getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(int gradeLevel) { this.gradeLevel = gradeLevel; }

    public void study(String subject) {
        System.out.println(fullName + " is studying " + subject);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", fullName='" + fullName + "', gradeLevel=" + gradeLevel + "}";
    }

    // Чтобы "compare multiple objects" было правильно
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

