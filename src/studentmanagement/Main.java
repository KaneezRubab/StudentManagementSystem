package studentmanagement;

import java.io.*;

//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.FileWriter;
//import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
    	
    	loadStudents();
    	
    	RecordOperations operations=new StudentManager();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("  STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Delete All Students");
            System.out.println("7. Exit");

           choice= getValidNumber("Enter your choice: ");
            switch (choice) {

            case 1:
                operations.addStudent();
                break;

            case 2:
                operations.viewStudents();
                break;

            case 3:
                operations.searchStudent();
                break;

            case 4:
                operations.updateStudent();
                break;

            case 5:
                operations.deleteStudent();
                break;

            case 6:
                deleteAllStudents();
                break;

            case 7:
                System.out.println("Program exited.");
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    public static void addStudent() {

        int id = getValidNumber("Enter Student ID: ");

        // Check duplicate Student ID
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Error: Student ID already exists!");
                return;
            }
        }

        String name = getValidText("Enter Student Name: ");
        int age = getValidNumber("Enter Student Age: ");
        String department = getValidText("Enter Department: ");

        Student student = new Student(id, name, age, department);

        students.add(student);

        saveStudents();

        System.out.println("Student added successfully!");
    }

    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            Person p = s;
            p.displayPerson();
            System.out.println("--------------------");
        }
    }
    
    public static void searchStudent() {

       int searchId=getValidNumber("Enter Student ID: ");
    	
        boolean found = false;

        for (Student s : students) {

            if (s.getId() == searchId) {

                System.out.println("\nStudent Found!");
                System.out.println("ID: " + s.getId());
                System.out.println("Name: " + s.getName());
                System.out.println("Age: " + s.getAge());
                System.out.println("Department: " + s.getDepartment());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
            
        
        }
    }
    
    
    public static void updateStudent() {

        int updateId= getValidNumber("Enter Student ID to Update: ");

        boolean found = false;

        for (Student s : students) {

            if (s.getId() == updateId) {

                System.out.println("Student Found!");

                String newName=getValidText("Enter New Name: ");

                int newAge= getValidNumber("Enter new Age: ");
                
                String newDepartment=getValidText("Enter New newDepartment: ");

                s.setName(newName);
                s.setAge(newAge);
                s.setDepartment(newDepartment);
                saveStudents();

                System.out.println("Student Updated Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }
    
    public static void deleteStudent() {

        int deleteId= getValidNumber("Enter Student ID to Delete: ");
        boolean found = false;

        for (Student s : students) {

            if (s.getId() == deleteId) {

                students.remove(s);
                saveStudents();

                System.out.println("Student Deleted Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student Not Found!");
        }
    }
    
    public static void deleteAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records available!");
            return;
        }

        System.out.print("Are you sure you want to delete ALL students? (yes/no): ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            students.clear();
            saveStudents();
            System.out.println("All student records deleted successfully!");
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }
    
    
    
    public static void saveStudents() {

        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {

                writer.write(
                    s.getId() + "|" +
                    s.getName() + "|" +
                    s.getAge() + "|" +
                    s.getDepartment() + "\n"
                );
            }

            writer.close();

            System.out.println("Records Saved Successfully!");

        } catch (IOException e) {

            System.out.println("Error saving records!");
        }
    }
    
    
    public static void loadStudents() {

        try {
            BufferedReader reader =
                new BufferedReader(new FileReader("students.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String department = data[3];

                    Student s = new Student(id, name, age, department);

                    students.add(s);
                    saveStudents();
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("No previous records found.");
        }
    }
    
    
    public static int getValidNumber(String message) {

        while (true) {

            try {
                System.out.print(message);

                int number = Integer.parseInt(input.nextLine());

                if (number <= 0) {
                    System.out.println("Please enter a positive number!");
                    continue;
                }

                return number;

            } catch (NumberFormatException e) {

                System.out.println("Invalid input! Please enter numbers only.");
            }
        }
    }
    
    public static String getValidText(String message) {

        while (true) {

            System.out.print(message);
            String text = input.nextLine().trim();

            if (text.matches("[a-zA-Z ]+")) {
                return text;
            }

            System.out.println("Invalid input! Letters only.");
        }
    }
}