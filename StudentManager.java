import java.io.*;
import java.util.*;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    // Add student
    public void addStudent(Student student) {
        if (searchStudent(student.getId()) != null) {
            System.out.println("Student with ID " + student.getId() + " already exists!");
            return;
        }
        students.add(student);
        saveToFile();

        System.out.println("Student added successfully.");
    }

    // View all students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

     // Search student
    public Student searchStudent(int id) {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    // Update student
    public void updateStudent(int id, String name,
                              int age, String course,
                              double marks) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        saveToFile();

        System.out.println("Student updated successfully!");
    }

    // Delete student
    public void deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);
        saveToFile();

        System.out.println("Student deleted successfully!");
    }

    // Save records to file
    public void saveToFile() {

        try (PrintWriter writer =
             new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Student student : students) {
                writer.println(student.toString());
            }

        } catch (IOException e) {
            System.out.println("Error saving records: "
                               + e.getMessage());
        }
    }

    // Load records from file
    public void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 5) {
                    continue;
                }

                try {
                    Student student = new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        Double.parseDouble(data[4])
                    );

                    if (searchStudent(student.getId()) == null) {
                        students.add(student);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid record.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading records: "
                               + e.getMessage());
        }
    }
}
