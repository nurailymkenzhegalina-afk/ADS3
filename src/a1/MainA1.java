package a1;

public class MainA1 {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Aruzhan Bek", 10);
        Student s2 = new Student(2, "Nurlan Sadu", 10);
        Student s3 = new Student(1, "Aruzhan Bek", 10); // тот же id, для сравнения

        Teacher t1 = new Teacher(101, "Dana Karim", "Math");
        School school = new School("Future School", "Kyzylorda", 500);

        System.out.println("=== Objects ===");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(t1);
        System.out.println(school);

        System.out.println("\n=== Methods ===");
        s1.study("OOP");
        t1.teach();
        school.open();

        System.out.println("\n=== Compare objects ===");
        System.out.println("s1 equals s2? " + s1.equals(s2));
        System.out.println("s1 equals s3? " + s1.equals(s3));
    }
}
