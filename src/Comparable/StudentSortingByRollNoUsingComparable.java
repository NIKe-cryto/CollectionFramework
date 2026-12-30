package Comparable;

import java.util.*;
public class StudentSortingByRollNoUsingComparable {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        int students = sc.nextInt();

	        ArrayList<Student> std = new ArrayList<>();
	        for (int i = 0; i < students; i++) {

	            int rollNumber = sc.nextInt();
	            String studentName = sc.next();

	            Student s = new Student(rollNumber, studentName);

	            std.add(s);
	        }
	        Collections.sort(std);
	        for (Student s : std) {
	            s.display();
	        }

	        sc.close();
	    }
	}

	class Student implements Comparable<Student> {

	    int rollNumber;
	    String studentName;

	    public Student(int rollNumber, String studentName) {
	        this.rollNumber = rollNumber;
	        this.studentName = studentName;
	    }

	    @Override
	    public int compareTo(Student std) {
	        return Integer.compare(this.rollNumber, std.rollNumber);
	    }

	    public void display() {
	        System.out.println("Roll Number: " + rollNumber +
	                ", Student Name: " + studentName);
	    }
	}


