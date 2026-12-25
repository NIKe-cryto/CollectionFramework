package Elc;
import java.util.*;
public class UpdatingStudentmarks {
	    public static void main(String[] args) {

	        int noofStudent = Integer.parseInt(IO.readln("Enter no. of Student: "));

	        ArrayList<Integer> marks = new ArrayList<>();

	        for (int i = 0; i < noofStudent; i++) {
	            marks.add(Integer.parseInt(IO.readln("Enter Marks: ")));
	        }

	        MarkList ml = new MarkList(marks);

	        ml.updateMarks();
	    }
	}

	class MarkList {

	    ArrayList<Integer> marks;

	    public MarkList(ArrayList<Integer> marks) {
	        this.marks = marks;
	    }

	    public void updateMarks() {

	        for (int mark : marks) {

	            if (mark < 0) {
	                IO.println("Invalid marks");
	                return;
	            }
	        }

	        IO.print("Marks After Attempt: ");

	        for (int mark : marks) {
	            IO.print(mark + " ");
	        }
	    }
	}


