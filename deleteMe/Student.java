public class Student {
    // NON-STATIC: every Student object has its own name
    private String name;
    // STATIC: there is ONE schoolName shared by all Students
    private static String schoolName = "Penn High School";
    public Student(String name) {
        this.name = name;
    }
    // NON-STATIC METHOD
    // Belongs to a specific Student object
    public void introduce() {
        System.out.println("Hi, my name is " + name);
    }
    // STATIC METHOD
    // Belongs to the Student class
    public static void printSchool() {
        System.out.println("We attend " + schoolName);
    }
}

