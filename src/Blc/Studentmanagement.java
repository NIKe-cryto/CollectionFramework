package Blc;

import java.util.ArrayList;

public class Studentmanagement {

	private ArrayList<Student> students;

	public Studentmanagement() {
		super();
		students = new ArrayList<>();
	}
	public void addStudent(Student students)
	{

        if (searchStudentByRollNumber(students.getRollno()) == null) {
        	this.students.add(students);
            IO.println("Student added successfully.");
        } else {
            IO.println("Student already exists.");
        }
	}
		
	
	
	private Student searchStudentByRollNumber(int rollno)
	{

        for (Student s : students) {

            if (s.getRollno() == rollno) {
                return s;
            }
        }

        return null;
		
		
	}
	public void displayAllStudent()
	{
	    if(students.isEmpty()) {
	        IO.println("Student List is Empty");
	        return;
	    }

	    for(Student s : students) {
	        IO.println(s.displayStudent());
	    }

	}
	
	
	public void updateStudentMarks(int rollNumber,double marks)
	{
		Student s = searchStudentByRollNumber(rollNumber);

        if (s != null) {

            if (marks >= 0 && marks <= 100) {
                s.setMarks(marks);
                IO.println("Marks updated successfully.");
            } else {
                IO.println("Invalid marks.");
            }
        } else {
            IO.println("Student Not Found!");
        }
	}
	
	public void deletStudentByRollNumber(int rollno)
	{


        Student s = searchStudentByRollNumber(rollno);

        if (s != null) {
            students.remove(s);
            IO.println("Student deleted successfully.");
        } else {
            IO.println("Student Not Found!");
        }
    }

}
