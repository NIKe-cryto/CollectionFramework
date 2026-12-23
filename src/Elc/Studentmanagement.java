package Elc;

import java.util.Scanner;
import Blc.Student;

public class Studentmanagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Blc.Studentmanagement sm = new Blc.Studentmanagement();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Update Student Marks");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int rollno = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    Student s = new Student(
                        name, rollno, course, marks, age
                    );

                    sm.addStudent(s);

                    break;

                case 2:

                    sm.displayAllStudent();

                    break;

                case 3:

                    System.out.print("Enter Roll Number: ");
                    int updateRoll = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    sm.updateStudentMarks(updateRoll, newMarks);

                    break;

                case 4:

                    System.out.print("Enter Roll Number: ");
                    int deleteRoll = sc.nextInt();

                    sm.deletStudentByRollNumber(deleteRoll);

                    break;

                case 5:

                    System.out.println(
                        "Thank you for using Student Management System!"
                    );

                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice! Please try again.");

            }
        }
    }
}
