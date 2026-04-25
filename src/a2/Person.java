package a2;
import java.util.Objects;

public abstract class Person {
    private int id;
    private String fullName;

    protected Person(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    // encapsulation: getters/setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    // polymorphism: subclasses implement their role
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + "{id=" + id + ", fullName='" + fullName + "'}";
    }

    // equals/hashCode: по id (логично для системы)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
