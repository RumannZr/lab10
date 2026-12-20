import java.util.Arrays;

public class Faculty {
    private final String name;
    private Department[] departments = new Department[0];
    private Dean dean;

    public Faculty(String name, Dean dean) {
        if (!appointDean(dean)) throw new IllegalArgumentException("Нужен декан");
        this.name = name;
    }

    public String getName() { return name; }

    public Department addDepartment(String name, String address) {
        for (Department department : departments) {
            if (department.getName().equalsIgnoreCase(name)) return department;
        }
        Department department = new Department(name, address);
        departments = Arrays.copyOf(departments, departments.length + 1);
        departments[departments.length - 1] = department;
        return department;
    }

    public boolean appointDean(Dean candidate) {
        if (candidate == null) return false;
        dean = candidate;
        return true;
    }

    public Dean getDean() { return dean; }

    public Department[] getDepartments() {
        return departments.clone();
    }
}
