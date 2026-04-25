package a1;


import java.util.Objects;

public class Teacher {
    private int id;
    private String fullName;
    private String subject;

    public Teacher() { }

    public Teacher(int id, String fullName, String subject) {
        this.id = id;
        this.fullName = fullName;
        this.subject = subject;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public void teach() {
        System.out.println(fullName + " teaches " + subject);
    }

    @Override
    public String toString() {
        return "Teacher{id=" + id + ", fullName='" + fullName + "', subject='" + subject + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Teacher)) return false;
        Teacher teacher = (Teacher) o;
        return id == teacher.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
