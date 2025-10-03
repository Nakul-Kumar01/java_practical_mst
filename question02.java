
import java.util.*;

// Custom Exception for Employee not found
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

public class EmployeeHashMap {

    private static HashMap<Integer, String> employeeMap = new HashMap<>();

    // Add employee
    public static void addEmployee(int id, String name) {
        employeeMap.put(id, name);
    }

    // Get employee by ID
    public static String getEmployeeName(int id) throws EmployeeNotFoundException {
        if (!employeeMap.containsKey(id)) {
            throw new EmployeeNotFoundException("Error: Employee ID not found!");
        }
        return employeeMap.get(id);
    }

    // Display all employees
    public static void displayEmployees() {
        for (Map.Entry<Integer, String> entry : employeeMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        System.out.println("Adding employees...");
        addEmployee(101, "John");
        addEmployee(102, "Jane");
        addEmployee(103, "Mike");

        System.out.println("Employee Map:");
        displayEmployees();

        try {
            System.out.println("Name for ID 102: " + getEmployeeName(102));
            System.out.println("Name for ID 999: " + getEmployeeName(999));
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
