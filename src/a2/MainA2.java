package a2;

import java.util.List;
import java.util.Scanner;

public class MainA2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SchoolService service = new SchoolService();

        // стартовые данные (можно удалить, если нельзя)
        service.addPerson(new Student(1, "Aruzhan Bek", 10));
        service.addPerson(new Teacher(100, "Dana Karim", "Math"));
        service.addPerson(new Student(2, "Nurlan Sadu", 11));
        service.addPerson(new Teacher(101, "Amina Zhan", "Informatics"));

        while (true) {
            System.out.println("\n=== A2 School Data Pool ===");
            System.out.println("1) Add Student");
            System.out.println("2) Add Teacher");
            System.out.println("3) Show All");
            System.out.println("4) Find by ID");
            System.out.println("5) Search by Name");
            System.out.println("6) Filter Students by Grade");
            System.out.println("7) Filter Teachers by Subject");
            System.out.println("8) Sort by Name");
            System.out.println("9) Sort by ID");
            System.out.println("10) Remove by ID");
            System.out.println("0) Exit");
            System.out.print("Choose: ");

            int choice = readInt(sc);

            switch (choice) {
                case 1 -> addStudent(sc, service);
                case 2 -> addTeacher(sc, service);
                case 3 -> printList(service.getAll());
                case 4 -> findById(sc, service);
                case 5 -> searchByName(sc, service);
                case 6 -> filterStudents(sc, service);
                case 7 -> filterTeachers(sc, service);
                case 8 -> printList(service.sortByNameAsc());
                case 9 -> printList(service.sortByIdAsc());
                case 10 -> removeById(sc, service);
                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addStudent(Scanner sc, SchoolService service) {
        System.out.print("Student id: ");
        int id = readInt(sc);
        System.out.print("Full name: ");
        String name = sc.nextLine();
        System.out.print("Grade level (1-12): ");
        int grade = readInt(sc);

        boolean ok = service.addPerson(new Student(id, name, grade));
        System.out.println(ok ? "Student added." : "ID already exists (equals() by id).");
    }

    private static void addTeacher(Scanner sc, SchoolService service) {
        System.out.print("Teacher id: ");
        int id = readInt(sc);
        System.out.print("Full name: ");
        String name = sc.nextLine();
        System.out.print("Subject: ");
        String subject = sc.nextLine();

        boolean ok = service.addPerson(new Teacher(id, name, subject));
        System.out.println(ok ? "Teacher added." : "ID already exists (equals() by id).");
    }

    private static void findById(Scanner sc, SchoolService service) {
        System.out.print("Enter id: ");
        int id = readInt(sc);
        Person p = service.findById(id);
        System.out.println(p == null ? "Not found." : p);
    }

    private static void searchByName(Scanner sc, SchoolService service) {
        System.out.print("Keyword: ");
        String k = sc.nextLine();
        List<Person> res = service.searchByName(k);
        printList(res);
    }

    private static void filterStudents(Scanner sc, SchoolService service) {
        System.out.print("Grade: ");
        int g = readInt(sc);
        List<Student> res = service.filterStudentsByGrade(g);
        if (res.isEmpty()) System.out.println("No students found.");
        else res.forEach(System.out::println);
    }

    private static void filterTeachers(Scanner sc, SchoolService service) {
        System.out.print("Subject keyword: ");
        String s = sc.nextLine();
        List<Teacher> res = service.filterTeachersBySubject(s);
        if (res.isEmpty()) System.out.println("No teachers found.");
        else res.forEach(System.out::println);
    }

    private static void removeById(Scanner sc, SchoolService service) {
        System.out.print("Enter id: ");
        int id = readInt(sc);
        boolean ok = service.removeById(id);
        System.out.println(ok ? "Removed." : "Not found.");
    }

    private static void printList(List<? extends Person> list) {
        if (list.isEmpty()) {
            System.out.println("Empty.");
            return;
        }
        for (Person p : list) {
            System.out.println(p); // polymorphism -> toString() разных классов
        }
    }

    // безопасное чтение int + чтобы Scanner не “съедал” строку
    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Please enter a number: ");
        }
        int val = sc.nextInt();
        sc.nextLine(); // consume endline
        return val;
    }
}
