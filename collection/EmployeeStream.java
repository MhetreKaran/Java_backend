import java.util.ArrayList;

public class EmployeeStream {

    public static void main(String[] args) {
        ArrayList<Integer> salaries = new ArrayList<>();
        salaries.add(20000);
        salaries.add(25000);
        salaries.add(30000);
        salaries.add(40000);
        salaries.add(50000);
        salaries.add(60000);

        System.out.println("Salary: ");
        for (Integer salary : salaries) {
            System.out.print(salary + " ");
        }
        System.out.println(); // Print a new line
        System.out.println("salary greater than 30000: "); // Print a new line
        salaries.stream()
                .filter(salary -> salary > 30000)
                .forEach(salary -> System.out.print(salary + " "));
        System.out.println(); // Print a new line
        System.out.println("Increase salary by 5000"); // Print a new line
        salaries.stream()
                .map(salary -> salary + 5000) // Increase salary by 5000
                .forEach(salary -> System.out.print(salary + " "));
        System.out.println(); // Print a new line
        System.out.println("Sorted Salary: ");
        salaries.stream()
                .sorted() // Sort in ascending order
                .forEach(salary -> System.out.print(salary + " "));
        System.out.println(); // Print a new line
        long count = salaries.stream()
                .filter(salary -> salary > 30000)
                .count(); // Count the number of salaries greater than 30000
        System.out.println("Number of salaries greater than 30000: " + count);
    }
}
