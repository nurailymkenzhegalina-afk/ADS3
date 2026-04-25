package a2;

import java.util.*;

public class SchoolService {
    // data pool
    private final List<Person> people = new ArrayList<>();

    // ADD
    public boolean addPerson(Person p) {
        if (people.contains(p)) return false; // equals() по id
        people.add(p);
        return true;
    }

    // READ
    public List<Person> getAll() {
        return new ArrayList<>(people);
    }

    // SEARCH by id
    public Person findById(int id) {
        for (Person p : people) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    // SEARCH by name (contains, case-insensitive)
    public List<Person> searchByName(String keyword) {
        String k = keyword.toLowerCase();
        List<Person> result = new ArrayList<>();
        for (Person p : people) {
            if (p.getFullName().toLowerCase().contains(k)) {
                result.add(p);
            }
        }
        return result;
    }

    // FILTER: only students of certain grade
    public List<Student> filterStudentsByGrade(int grade) {
        List<Student> result = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof Student) { // polymorphism + runtime type
                Student s = (Student) p;
                if (s.getGradeLevel() == grade) result.add(s);
            }
        }
        return result;
    }

    // FILTER: only teachers by subject
    public List<Teacher> filterTeachersBySubject(String subject) {
        String sub = subject.toLowerCase();
        List<Teacher> result = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof Teacher) {
                Teacher t = (Teacher) p;
                if (t.getSubject().toLowerCase().contains(sub)) result.add(t);
            }
        }
        return result;
    }

    // REMOVE by id
    public boolean removeById(int id) {
        Person p = findById(id);
        if (p == null) return false;
        return people.remove(p);
    }

    // SORTING: by name A-Z
    public List<Person> sortByNameAsc() {
        List<Person> copy = new ArrayList<>(people);
        copy.sort(Comparator.comparing(Person::getFullName, String.CASE_INSENSITIVE_ORDER));
        return copy;
    }

    // SORTING: by id
    public List<Person> sortByIdAsc() {
        List<Person> copy = new ArrayList<>(people);
        copy.sort(Comparator.comparingInt(Person::getId));
        return copy;
    }
}
