import java.util.ArrayList;
import java.util.List;

public class Course {
    private String title;
    private int id;
    private List<Student> students;

    public Course(String title, int id) {
        this.title = title;
        this.id = id;
        this.students = new ArrayList<>();
    }

    public String getTitle() { return title; }
    public int getId() { return id; }
    public List<Student> getStudents() { return students; }
    public void addStudent(Student student) {
        if (students == null) students = new ArrayList<>();
        if (student != null && !students.contains(student)) {
            students.add(student);
        }
    }
}