public class Researcher extends Employee {
    private final String researchArea;

    public Researcher(int id, String fullName, String email,
                      String researchArea, Department department) {
        super(id, fullName, email);
        this.researchArea = researchArea;
        if (department == null || !department.registerEmployee(this)) {
            throw new IllegalArgumentException("Не удалось закрепить за кафедрой");
        }
    }

    public String getResearchArea() { return researchArea; }
}
