package controller;

import model.Student;
import service.StudentService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService service=new StudentService();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n1 Add Student");
            System.out.println("2 Remove Student");
            System.out.println("3 Search Student");
            System.out.println("4 Display Students");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Course: ");
                    String course = scanner.nextLine();

                    Student student = new Student(id, name, age, course);

                    service.addStudent(student);

                    break;

                case 2:
                    System.out.print("Enter ID to remove: ");
                    int removeId = scanner.nextInt();

                    service.removeStudent(removeId);

                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = scanner.nextInt();

                    service.searchStudent(searchId);

                    break;

                case 4:
                    service.displayStudents();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice");

            }

        }

    }

}