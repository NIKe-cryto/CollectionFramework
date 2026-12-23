package Blc;

public class Student {

	private String name;
	private int rollno;
	private String course;
	private double marks;
	private int age;
	
	public Student(String name, int rollno, String course, double marks, int age) {
		super();
		this.name = name;
		this.rollno = rollno;
		this.course = course;
		this.marks = marks;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

		public String displayStudent() {
		return "student [name=" + name + ", rollno=" + rollno + ", course=" + course + ", marks=" + marks + ", age="
				+ age + "]";
	}
	
	
}
