public abstract class Employee {
    // В учебной модели социальный код служит идентификатором.
    private final int id;
    private final String email;
    private final String fullName;

    protected Employee(int id, String fullName, String email) {
        this.email = email;
        this.id = id;
        this.fullName = fullName;
    }

    public String getEmail() { return email; }
    public int getId() { return id; }
    public String getFullName() { return fullName; }
}
