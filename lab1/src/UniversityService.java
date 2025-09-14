import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class UniversityService {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    public UniversityService() {
        loadData();
    }

    public void addStudent(Student student) {
        if (student != null && !students.contains(student)) {
            students.add(student);
        }
    }

    public void addCourse(Course course) {
        if (course != null && !courses.contains(course)) {
            courses.add(course);
        }
    }

    public List<Student> findStudentsByCourse(Course course) {
        List<Student> result = new ArrayList<>();
        if (course != null && course.getStudents() != null) {
            for (Student s : students) {
                if (s != null && s.getCourses() != null && s.getCourses().contains(course)) {
                    result.add(s);
                }
            }
        }
        return result;
    }

    public List<Course> filterCoursesByStudentCount(int minStudents) {
        List<Course> result = new ArrayList<>();
        if (courses != null) {
            for (Course c : courses) {
                if (c != null && c.getStudents() != null && c.getStudents().size() >= minStudents) {
                    result.add(c);
                }
            }
            result.sort((c1, c2) -> Integer.compare(c1.getStudents().size(), c2.getStudents().size()));
        }
        return result;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void saveData() {
        try (PrintWriter writer = new PrintWriter("data.txt")) {
            writer.println("# Курсы");
            for (Course c : courses) {
                if (c != null && c.getStudents() != null) {
                    writer.println("COURSE," + c.getId() + "," + c.getTitle());
                    for (Student s : c.getStudents()) {
                        if (s != null) {
                            writer.println("STUDENT," + s.getName() + "," + s.getId() + "," + c.getId());
                        }
                    }
                }
            }
            writer.println("# Студенты без курсов");
            for (Student s : students) {
                if (s != null && s.getCourses() != null && s.getCourses().isEmpty()) {
                    writer.println("STUDENT," + s.getName() + "," + s.getId() + ",0");
                }
            }
            System.out.println("Данные сохранены в data.txt");
        } catch (IOException e) {
            System.out.println("Ошибка сохранения данных: " + e.getMessage());
        }
    }

    private void loadData() {
        File file = new File("data.txt");
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.startsWith("#")) continue;
                    String[] parts = line.split(",");
                    if (parts[0].equals("COURSE")) {
                        int id = Integer.parseInt(parts[1]);
                        String title = parts[2];
                        Course course = new Course(title, id);
                        courses.add(course);
                    } else if (parts[0].equals("STUDENT")) {
                        String name = parts[1];
                        int id = Integer.parseInt(parts[2]);
                        int courseId = Integer.parseInt(parts[3]);
                        Student student = new Student(name, id);
                        students.add(student);
                        if (courseId != 0) {
                            Course course = courses.stream().filter(c -> c.getId() == courseId).findFirst().orElse(null);
                            if (course != null) {
                                student.addCourse(course);
                                course.addStudent(student);
                                System.out.println("Загружен студент " + name + " к курсу " + course.getTitle() + ".");
                            }
                        } else {
                            System.out.println("Загружен студент " + name + " без курса.");
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Ошибка загрузки данных: " + e.getMessage());
            }
        } else {
            Course math = new Course("Math", 1);
            courses.add(math);
            saveData();
        }
    }
}