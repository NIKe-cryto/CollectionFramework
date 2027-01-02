package Hashset;

import java.util.*;
public class EmployeeHashCollisionUsingHashSet {

	    public static void main(String[] args) {

	        HashSet<Employee> hs = new HashSet<>();

	        int noofEmployee = Integer.parseInt(IO.readln().trim());

	if(noofEmployee<=0)
	{
	    IO.println("Invalid number of employees");
	    System.exit(0);
	}
	        for (int i = 0; i < noofEmployee; i++) {

	            int employeeId = Integer.parseInt(IO.readln().trim());
	            String employeeName = IO.readln();

	            Employee em = new Employee(employeeId, employeeName);

	            hs.add(em);
	        IO.println("Hash Code: " + em.hashCode());
	        }

	        IO.println("HashSet Size: " + hs.size());
	    }
	}

	class Employee {

	    int employeeId;
	    String employeeName;

	    public Employee(int employeeId, String employeeName) {
	        this.employeeId = employeeId;
	        this.employeeName = employeeName;
	    }

	    @Override
	    public int hashCode() {
	        return 1;
	    }

	    @Override
	    public boolean equals(Object obj) {

	        if (this == obj)
	            return true;

	        if (obj == null || getClass() != obj.getClass())
	            return false;

	        Employee emp = (Employee) obj;

	        return this.employeeId == emp.employeeId;
	    }

	    @Override
	    public String toString() {
	        return employeeId + " " + employeeName;
	    }
	}

