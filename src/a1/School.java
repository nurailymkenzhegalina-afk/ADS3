package a1;


public class School {
    private String name;
    private String address;
    private int studentCount;

    public School() { }

    public School(String name, String address, int studentCount) {
        this.name = name;
        this.address = address;
        this.studentCount = studentCount;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getStudentCount() { return studentCount; }
    public void setStudentCount(int studentCount) { this.studentCount = studentCount; }

    public void open() {
        System.out.println("School " + name + " is now open!");
    }

    @Override
    public String toString() {
        return "School{name='" + name + "', address='" + address + "', studentCount=" + studentCount + "}";
    }
}
