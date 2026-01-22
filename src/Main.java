public class Main {
    public static void main(String[] args) {

        StudentDAO.addStudent(1, "Ali", 10);
        StudentDAO.getAllStudents();
        StudentDAO.updateGrade(1, 11);
        StudentDAO.deleteStudent(1);
    }
}
