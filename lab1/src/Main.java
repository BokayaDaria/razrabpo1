import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UniversityService service = new UniversityService();
        Scanner scanner = new Scanner(System.in);

        Course math = new Course("Math", 1);
        Student s1 = new Student("Anna", 101);
        s1.addCourse(math);
        Student s2 = new Student("Bob", 102);
        s2.addCourse(math);
        math.addStudent(s1);
        math.addStudent(s2);
        service.addStudent(s1);
        service.addStudent(s2);
        service.addCourse(math);

        System.out.println("=== Учёт студентов ===");
        System.out.println("1. Поиск студентов по курсу (введите ID курса)");
        System.out.println("2. Фильтрация курсов по числу студентов (>=)");
        System.out.print("Выберите действие (1 или 2): ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Введите ID курса: ");
            int id = scanner.nextInt();
            Course course = service.getCourses().stream()
                    .filter(c -> c.getId() == id)
                    .findFirst()
                    .orElse(null);
            if (course != null) {
                List<Student> found = service.findStudentsByCourse(course);
                System.out.println("Студенты на курсе: " + found.stream().map(Student::getName).toList());
            } else {
                System.out.println("Курс с ID " + id + " не найден.");
            }
        } else if (choice == 2) {
            System.out.print("Введите минимальное число студентов: ");
            int min = scanner.nextInt();
            List<Course> filtered = service.filterCoursesByStudentCount(min);
            System.out.println("Курсы с >= " + min + " студентами: " + filtered.stream().map(Course::getTitle).toList());
        } else {
            System.out.println("Неверный выбор. Завершение программы.");
        }

        scanner.close();
    }
}