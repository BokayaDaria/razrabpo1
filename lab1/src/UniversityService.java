import java.util.ArrayList;
import java.util.List;

public class UniversityService {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    // Методы для добавления (для теста)
    public void addStudent(Student student) { students.add(student); }
    public void addCourse(Course course) { courses.add(course); }

    // Поиск студентов по курсу
    public List<Student> findStudentsByCourse(Course course) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getCourses() != null && s.getCourses().contains(course)) {
                result.add(s);
            }
        }
        return result;
    }

    // Фильтрация курсов по числу студентов
    public List<Course> filterCoursesByStudentCount(int minStudents) {
        List<Course> result = new ArrayList<>();
        for (Course c : courses) {
            if (c.getStudents() != null && c.getStudents().size() >= minStudents) {
                result.add(c);
            }
        }
        return result;
    }
}