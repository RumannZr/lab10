public class Course {
    private final String title;
    private final int id;
    private final int weeklyHours;
    private Lecturer lecturer;

    Course(int id, String title, int weeklyHours) {
        if (id <= 0 || weeklyHours <= 0 || title.isBlank()) {
            throw new IllegalArgumentException("Неверные данные курса");
        }
        this.id = id;
        this.weeklyHours = weeklyHours;
        this.title = title;
    }

    public int getId() { return id; }
    public int getWeeklyHours() { return weeklyHours; }
    public String getTitle() { return title; }
    public Lecturer getLecturer() { return lecturer; }

    public void assignLecturer(Lecturer lecturer) {
        if (lecturer == null) throw new IllegalArgumentException("Не выбран преподаватель");
        this.lecturer = lecturer;
    }
}
