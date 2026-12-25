import java.util.ArrayList;

public class EmployeeManagement {

    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();

        employees.add("Karan");
        employees.add("Rahul");
        employees.add("Amit");
        employees.add("Priya");
        employees.add("Sneha");

        for (String employee : employees) {
            System.out.println("Employee Name: " + employee);
        }
        System.out.println("Total Employees: " + employees.size());

        System.out.println("Second Employee: " + employees.get(1));

        employees.set(2, "Anjali");

        employees.remove(4);

        System.out.println("check karan is available or not: " + employees.contains("Karan"));

        for (String employee : employees) {
            System.out.println("Employee Name: " + employee);
        }
    }
}
