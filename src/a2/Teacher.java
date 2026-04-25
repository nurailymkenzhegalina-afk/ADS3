package a2;


public class Teacher extends Person {
    private String subject;

    public Teacher(int id, String fullName, String subject) {
        super(id, fullName);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public String getRole() {
        return "Teacher";
    }

    @Override
    public String toString() {
        return super.toString().replace("}", "") + ", subject='" + subject + "'}";
    }
}

