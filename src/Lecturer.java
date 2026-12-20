public class Lecturer extends Researcher {
    private final String academicTitle;

    public Lecturer(int id, String fullName, String email, String researchArea,
                    Department department, String academicTitle) {
        super(id, fullName, email, researchArea, department);
        this.academicTitle = academicTitle;
    }

    public String getAcademicTitle() { return academicTitle; }
}
