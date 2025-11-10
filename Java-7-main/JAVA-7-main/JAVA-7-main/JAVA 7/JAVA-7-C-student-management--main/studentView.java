package view;

import controller.StudentDAO;
import model.Student;
import java.util.*;

public class StudentView {
    private Scanner sc = new Scanner(System.in);
    private StudentDAO dao = new StudentDAO();

    public void showMenu() {
        while (true) {
            System.out.println("\n==== Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAll();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, dept, marks);
        if (dao.addStudent(s))
            System.out.println("Student added successfully!");
        else
            System.out.println("Failed to add student.");
    }

    private void viewAll() {
        List<Student> list = dao.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("No records found.");
        } else {
            list.forEach(System.out::println);
        }
    }

    private void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter new Name: ");
        String name = sc.nextLine();
        System.out.print("Enter new Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter new Marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, dept, marks);
        if (dao.updateStudent(s))
            System.out.println("Record updated successfully!");
        else
            System.out.println("Failed to update record.");
    }

    private void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        if (dao.deleteStudent(id))
            System.out.println("Record deleted successfully!");
        else
            System.out.println("Failed to delete record.");
    }
}
