import java.util.Arrays;

public class Department {
    private final String name;
    private final String address;
    private Employee[] employees = new Employee[0];

    public Department(String name, String address) {
        this.address = address;
        this.name = name;
    }

    public String getAddress() { return address; }
    public String getName() { return name; }

    public boolean registerEmployee(Employee employee) {
        if (employee == null) return false;
        for (Employee current : employees) {
            if (current.getId() == employee.getId()) return false;
        }
        employees = Arrays.copyOf(employees, employees.length + 1);
        employees[employees.length - 1] = employee;
        return true;
    }

    public Employee[] getEmployees() {
        return employees.clone();
    }
}
