import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class University {
    private Faculty[] faculties = new Faculty[0];
    private Course[] courses = new Course[0];

    public Faculty addFaculty(String name, Dean dean) {
        for (Faculty current : faculties) {
            if (current.getName().equalsIgnoreCase(name)) {
                throw new IllegalArgumentException("Факультет уже существует");
            }
        }
        Faculty faculty = new Faculty(name, dean);
        faculties = Arrays.copyOf(faculties, faculties.length + 1);
        faculties[faculties.length - 1] = faculty;
        return faculty;
    }

    public Course addCourse(int id, String title, int weeklyHours) {
        for (Course course : courses) {
            if (course.getId() == id) {
                throw new IllegalArgumentException("Номер курса уже занят");
            }
        }
        Course course = new Course(id, title, weeklyHours);
        courses = Arrays.copyOf(courses, courses.length + 1);
        courses[courses.length - 1] = course;
        return course;
    }

    public int getEmployeeCount() {
        Set<Integer> ids = new HashSet<>();
        for (Faculty faculty : faculties) {
            ids.add(faculty.getDean().getId());
            for (Department department : faculty.getDepartments()) {
                for (Employee employee : department.getEmployees()) {
                    ids.add(employee.getId());
                }
            }
        }
        return ids.size();
    }

    public Faculty[] getFaculties() { return faculties.clone(); }
    public Course[] getCourses() { return courses.clone(); }
}
