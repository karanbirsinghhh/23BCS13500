experiment2.2
  import java.io.*;
import java.util.*;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;      // Autoboxing example
    private String name;
    private Double salary;   // Autoboxing example

    public Employee(Integer id, String name, Double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}

public class SimpleEmployeeSystem {
    public static void main(String[] args) {
        // Create some employees (Autoboxing int → Integer, double → Double)
        Employee e1 = new Employee(101, "John", 50000.0);
        Employee e2 = new Employee(102, "Alice", 60000.0);

        // Store employees in a list
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);

        // Serialize (save) to file
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("employees.ser"))) {
            oos.writeObject(employees);
            System.out.println("Employees saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }

        // Deserialize (read) from file
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("employees.ser"))) {
            ArrayList<Employee> loadedEmployees = (ArrayList<Employee>) ois.readObject();
            System.out.println("\nLoaded Employees from File:");
            for (Employee emp : loadedEmployees) {
                System.out.println(emp);
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading: " + e.getMessage());
        }
    }
}
