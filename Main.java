
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        manager.loadFromFile();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = readInt(sc);

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = readInt(sc);

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = readInt(sc);

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = readDouble(sc);

                    manager.addStudent(
                        new Student(id, name, age, course, marks)
                    );

                    break;

                case 2:

                    manager.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    id = readInt(sc);

                    Student student = manager.searchStudent(id);

                    if (student != null) {
                        manager.viewStudents();
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID: ");
                    id = readInt(sc);

                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    age = readInt(sc);

                    System.out.print("Enter New Course: ");
                    course = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    marks = readDouble(sc);

                    manager.updateStudent(
                        id, name, age, course, marks
                    );

                    break;

                case 5:

                    System.out.print("Enter Student ID: ");
                    id = readInt(sc);

                    manager.deleteStudent(id);

                    break;

                case 6:

                    System.out.println("Thank you for using the system!");

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Read integer safely
    public static int readInt(Scanner sc) {

        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            sc.nextLine();
        }

        int value = sc.nextInt();
        sc.nextLine();

        return value;
    }

    // Read double safely
    public static double readDouble(Scanner sc) {

        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.nextLine();
        }

        double value = sc.nextDouble();
        sc.nextLine();

        return value;
    }
}
