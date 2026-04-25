import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить студента");
            System.out.println("2 - Показать всех студентов");
            System.out.println("3 - Обновить оценку студента");
            System.out.println("4 - Удалить студента");
            System.out.println("0 - Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();








            
            switch (choice) {
                case 1:
                    System.out.print("Введите ID студента: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Введите имя студента: ");
                    String name = scanner.nextLine();

                    System.out.print("Введите оценку: ");
                    int grade = scanner.nextInt();

                    StudentDAO.addStudent(id, name, grade);
                    break;

                case 2:
                    StudentDAO.getAllStudents();
                    break;

                case 3:
                    System.out.print("Введите ID студента для обновления: ");
                    int updateId = scanner.nextInt();

                    System.out.print("Введите новую оценку: ");
                    int newGrade = scanner.nextInt();

                    StudentDAO.updateGrade(updateId, newGrade);
                    break;

                case 4:
                    System.out.print("Введите ID студента для удаления: ");
                    int deleteId = scanner.nextInt();

                    StudentDAO.deleteStudent(deleteId);
                    break;

                case 0:
                    running = false;
                    System.out.println("Выход из программы");
                    break;

                default:
                    System.out.println("Неверный выбор, попробуйте снова");
            }
        }

        scanner.close();
    }
}



