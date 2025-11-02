import java.io.*;
import java.util.*;

public class StudentManager {
    private List<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.txt";

    public StudentManager() {
        loadFromFile();
    }

    public void addStudent(Student s) {
        students.add(s);
        saveToFile();
        System.out.println("✅ Student added successfully!\n");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students found.\n");
            return;
        }
        System.out.println("📋 Student List:");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println();
    }

    public void updateStudent(int id, Scanner sc) {
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("Enter new name: ");
                s.setName(sc.next());
                System.out.print("Enter new age: ");
                s.setAge(sc.nextInt());
                System.out.print("Enter new marks: ");
                s.setMarks(sc.nextDouble());
                saveToFile();
                System.out.println("✅ Student updated successfully!\n");
                return;
            }
        }
        System.out.println("❌ Student ID not found.\n");
    }

    public void deleteStudent(int id) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                saveToFile();
                System.out.println("🗑️ Student deleted successfully!\n");
                return;
            }
        }
        System.out.println("❌ Student ID not found.\n");
    }

    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.getId() + "," + s.getName() + "," + s.getAge() + "," + s.getMarks());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error saving to file: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                double marks = Double.parseDouble(data[3]);
                students.add(new Student(id, name, age, marks));
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error loading from file: " + e.getMessage());
        }
    }
}
