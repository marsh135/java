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

    //Accessor
    public String getName() {
        return name;
    }
    //Mutator
    public void setName(String name) {
        this.name = name;
    }

    //Accessor
    public int getGrade() {
        return grade;
    }
    //Mutator
    public void setGrade(int grade) {
        this.grade = grade;
    }

    //Accessor
    public String getCourse() {
        return course;
    }
    //Mutator
    public void setCourse(String course) {
        this.course = course;
    }
    //To String, non-static-  belongs to the instance, not the class
    //this can be invoked directly on the object: ex: s1.toString();
    public String toString(){
        return this.getName()+ ",grade " + this.getGrade() + ",studies " + this.getCourse() + " at "+ getSchool()+".";

    }

    //Accessor for the school, but it is static
    //All students go to the same school, no the information does
    //not change.  You CANNOT call a mutator on School, as it is
    //static, and belongs to ALL INSTANCES of the object
    //(all objects in the class)
    public static String getSchool() {
        return school;
    }

    //Accessor for the school, but it is static
    //All students go to the same school, no the information does
    //not change.  You CANNOT call a mutator on School, as it is
    //static, and belongs to ALL INSTANCES of the object
    //(all objects in the class)
    //This includes the student's name, as accessed with the.getName() method
    //to call, you must call by ClassName.MethodName(OBJECT NAME)
    //so in this case, Student.getSchool(s1)
    public static String getSchool(Student s) {
        return s.getName() + " goes to " + school;
    }

    //Accessor for the department, but it is static
    //All students are in the same dept
    //You CANNOT call a mutator on dept, as it is
    //static, and belongs to ALL INSTANCES of the object
    //(all objects in the class)
    public static String getDept() {
        return department;
    }


    //Static reference to the toString() method, which must be called
    //using the ClassName.MethodName(OBJECT), rather than object.toString()
    //to use the object.toString(), YOU WOULD NEED TO WRITE THE MTHOD NON-STATICALLY
    public static String toString(Student s){
        return s.getName()+ ",grade " + s.getGrade() + ",studies " + s.getCourse() + " at "+ getSchool()+".";
    }
}
