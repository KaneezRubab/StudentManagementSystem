package studentmanagement;

import java.util.*;
import java.io.*;

public class Main {

    static Scanner input = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
    static String file = "students.txt";

    public static void main(String[] args) {
        loadStudents();
        RecordOperations operations = new StudentManager();
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Delete All Students");
            System.out.println("7. Exit");
            choice = getValidNumber("Enter choice: ");

            switch (choice) {
                case 1: operations.addStudents();
                break;
                case 2: operations.viewStudents();
                break;
                case 3: operations.searchStudents();
                break;
                case 4: operations.updateStudents();
                break;
                case 5: operations.deleteStudents();
                break;
                case 6: operations.deleteAllStudents(); 
                break;
                case 7: System.out.println("Program exited.");
                break;
                
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 7);
    }

    public static void addStudent() {
        int id = getValidNumber("Enter ID: ");

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        String name = getValidText("Enter Name: ");
        int age = getValidNumber("Enter Age: ");
        String department = getValidText("Enter Department: ");

        students.add(new Student(id, name, age, department));
        saveStudents();
        System.out.println("Student added successfully!");
    }

    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No data found!");
            return;
        }

        for (Student s : students) {
            Person p = s;
            p.displayPerson();
            System.out.println("--------------------");
        }
    }

    public static void searchStudent() {
        int id = getValidNumber("Enter Student ID: ");

        for (Student s : students) {
            if (s.getId() == id) {
                s.displayPerson();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public static void updateStudent() {
        int id = getValidNumber("Enter ID to update: ");

        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(getValidText("Enter New Name: "));
                s.setAge(getValidNumber("Enter New Age: "));
                s.setDepartment(getValidText("Enter New Department: "));
                saveStudents();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public static void deleteStudent() {
        int id = getValidNumber("Enter ID to delete: ");

        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                saveStudents();
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public static void deleteAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        System.out.print("Delete all students? (yes/no): ");
        if (input.nextLine().equalsIgnoreCase("yes")) {
            students.clear();
            saveStudents();
            System.out.println("All records deleted!");
        } else {
            System.out.println("Delete cancelled!");
        }
    }

    public static int getValidNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                int number = Integer.parseInt(input.nextLine());
                if (number > 0) return number;
                System.out.println("Enter a positive number!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter numbers only.");
            }
        }
    }

    public static String getValidText(String message) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine().trim();

            if (text.matches("[a-zA-Z ]+") && !text.isEmpty())
                return text;

            System.out.println("Invalid input! Enter letters only.");
        }
    }

    public static void saveStudents() {
        try (FileWriter writer = new FileWriter(file)) {
            for (Student s : students) {
                writer.write(s.getId() + "|" + s.getName() + "|" +
                        s.getAge() + "|" + s.getDepartment() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving records!");
        }
    }

    public static void loadStudents() {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|", -1);

                if (data.length == 4) {
                    students.add(new Student(
                        Integer.parseInt(data[0]), data[1],
                        Integer.parseInt(data[2]), data[3]));
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No previous records found.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records!");
        }
    }
}
