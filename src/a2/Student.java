package a2;


public class Student extends Person {
    private int gradeLevel; // 1..12

    public Student(int id, String fullName, int gradeLevel) {
        super(id, fullName);
        this.gradeLevel = gradeLevel;
    }

    public int getGradeLevel() { return gradeLevel; }
    public void setGradeLevel(int gradeLevel) { this.gradeLevel = gradeLevel; }

    @Override
    public String getRole() {
        return "Student";
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", gradeLevel=" + gradeLevel + "}";
    }
}
