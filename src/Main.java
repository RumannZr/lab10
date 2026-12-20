import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        University university = new University();
        Dean dean = new Dean(101, "Крыловецкий А. А.", "krilAA@example.org");
        Faculty faculty = university.addFaculty("Факультет компьютерных наук", dean);
        Department software = faculty.addDepartment("Программирование", "ул. Мира, 7");
        Department analytics = faculty.addDepartment("Анализ данных", "ул. Мира, 9");

        Lecturer lecturer = new Lecturer(102, "Толстобров А. П.", "ak47@example.org",
                "Управление Данными", software, "профессор");
        Researcher researcher = new Researcher(103, "Ушаков В. А.",
                "endovaswag@example.org", "Frontend", analytics);
        software.registerEmployee(new Administrator(104, "Соломатин Д. И.",
                "soloma@example.org"));

        Researcher intern = new Researcher(105, "Фролова В. В.", "deepseek@example.org",
                "Статистика", analytics);
        Course course = university.addCourse(201, "Управление Данными", 4);
        course.assignLecturer(lecturer);
        ResearchProject project = new ResearchProject("Анализ учебных данных",
                LocalDate.of(2026, 2, 1), LocalDate.of(2026, 6, 30));

        System.out.println("=== Университетская информационная система ===");
        System.out.println(faculty.getName());
        System.out.println("Декан: " + faculty.getDean().getFullName());
        System.out.println("Всего сотрудников: " + university.getEmployeeCount());
        for (Department department : faculty.getDepartments()) {
            System.out.printf("%nКафедра: %s (%s)%n", department.getName(), department.getAddress());
            for (Employee employee : department.getEmployees()) {
                System.out.printf("  №%d %s — %s%n", employee.getId(),
                        employee.getFullName(), employee.getEmail());
            }
        }
        System.out.printf("%nКурс №%d: %s, %d ч/нед.%n", course.getId(),
                course.getTitle(), course.getWeeklyHours());
        System.out.println("Преподаватель: " + course.getLecturer().getFullName());
        System.out.printf("%nПроект: %s (%s — %s)%n", project.getTitle(),
                project.getStartDate(), project.getEndDate());

        int researchHours = 32;
        int teachingHours = 16;
        if (args.length > 0 && args[0].equals("--input")) {
            Scanner input = new Scanner(System.in);
            researchHours = readHours(input, researcher);
            teachingHours = readHours(input, lecturer);
        }
        boolean first = project.addParticipant(researcher, researchHours);
        boolean second = project.addParticipant(lecturer, teachingHours);
        boolean duplicate = project.addParticipant(researcher, 10);
        boolean invalid = project.addParticipant(intern, -5);

        for (Participation entry : project.getParticipants()) {
            System.out.printf("  %s — %d ч.%n", entry.getResearcher().getFullName(), entry.getHours());
        }
        System.out.println("Добавление исследователя: " + result(first));
        System.out.println("Добавление преподавателя: " + result(second));
        System.out.println("Повторная запись: " + result(duplicate));
        System.out.println("Некорректные часы: " + result(invalid));
        if (!first || !second || duplicate || invalid || project.getParticipants().length != 2) {
            throw new IllegalStateException("Ошибка проверки участия");
        }
        System.out.println("Проверка пройдена: в проекте 2 участника.");
    }

    private static int readHours(Scanner input, Researcher person) {
        while (true) {
            System.out.print("Часы (" + person.getFullName() + "): ");
            if (!input.hasNextLine()) throw new IllegalStateException("Ввод завершён");
            try {
                int hours = Integer.parseInt(input.nextLine().trim());
                if (hours > 0) return hours;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Введите положительное целое число.");
        }
    }

    private static String result(boolean success) {
        return success ? "успешно" : "отказ";
    }
}
