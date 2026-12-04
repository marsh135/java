public class Student {
    private String name;  //the name of the student
    private int grade; //the grade of the student
    private String course;

    static String school = "Penn High School"; // BELONGS TO THE CLASS
    //EVERY OBJECT CREATED HAS THIS ATTRIBUTE
    static String department = "Computer Science";

    //Empty Constructor
    public Student() {
        this.name = "unknown";
        this.grade = 15;
        this.course = "Computer Science";
    }

    //Overload Constructor, single argument
    public Student(String name) {
        this.name = name;
        this.grade = 15;
        this.course = "Computer Science";
    }

    //Overload Constructor, double argument
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
        this.course = "Computer Science";
    }

    //Overload Constructor, three arguments
    public Student(String name, int grade, String course) {
        this.name = name;
        this.grade = grade;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public static String getSchool() {
        return school;
    }

    public static void setSchool(String school) {
        Student.school = school;
    }

    public static String getDepartment() {
        return department;
    }

    public static void setDepartment(String department) {
        Student.department = department;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                ", course='" + course + '\'' +
                '}';
    }
}
