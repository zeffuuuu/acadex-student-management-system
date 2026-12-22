public class Student{

    // Fields 
    private String name;
    private String studentId;
    private int age;
    private String course;
    private int semester;
    private double cgpa;
    private int attendance;
 
    // Const
    public Student(String name, String studentId, int age,
                   String course, int semester, double cgpa,
                   int attendance) {
        this.name = name;
        this.studentId = studentId;
        this.age = age;
        this.course = course;
        this.semester = semester;
        this.cgpa = cgpa;
        this.attendance = attendance;
    }
 

    // Getter methods
    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public int getSemester() {
        return semester;
    }

    public double getCgpa() {
        return cgpa;
    }

    public int getAttendance() {
        return attendance;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public void setAttendance(int attendance) {
        this.attendance = attendance;
    }

    // Overridden by the derived classes
    public String getDetails() {
        return "Name: " + name
                + "\nStudent ID: " + studentId
                + "\nAge: " + age
                + "\nCourse: " + course
                + "\nSemester: " + semester
                + "\nCGPA: " + cgpa
                + "\nAttendance: " + attendance + "%";
    }

    public void displayInfo() {
        System.out.println(getDetails());
    }
}
