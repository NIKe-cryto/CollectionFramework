package Comparator;
import java.util.*;
public class SortEmployeesByNameUsingComparator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number of employee: ");
        int noofEmp = sc.nextInt();

        ArrayList<Employee> em = new ArrayList<>();

        for (int i = 0; i < noofEmp; i++) {

            System.out.println("Enter employeeId: ");
            int employeeId = sc.nextInt();

            System.out.println("Enter employeeName: ");
            String employeeName = sc.next();

            Employee e = new Employee(employeeId, employeeName);

            em.add(e);
        }

        // Comparator using anonymous inner class
        Comparator<Employee> com = new Comparator<>() {

            @Override
            public int compare(Employee e1, Employee e2) {

                return e1.employeeName.compareTo(e2.employeeName);
            }
        };

        Collections.sort(em, com);

        for (Employee employee : em) {
            employee.display();
        }

        sc.close();
    }
}

class Employee {

    int employeeId;
    String employeeName;

    public Employee(int employeeId, String employeeName) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    public void display() {
        System.out.println("Employee ID: " + employeeId +
                ", Employee Name: " + employeeName);
    }
}
