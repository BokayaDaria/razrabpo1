import java.util.List;

public class Course {
    private String title;
    private int id;
    private List<Student> students;
    private Teacher teacher;

    public Course(String title, int id) {
        this.title = title;
        this.id = id;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public void addStudent(Student student) { if (students != null) students.add(student); }
    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }
}