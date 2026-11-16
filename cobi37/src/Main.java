public class Main {
    public static void main(String[] args)
    {
        Student s1 =  new Student();
        Student s2 = new Student("Ben");
        Student s3 =  new Student("Steve", 11);
        Student s4 =  new Student("Mary", 11, "Health Sciences");
        s1.setName("Ashley");
        s1.setGrade(12);

        System.out.println(Student.getSchool());

        System.out.println(s1.toString());


        System.out.println(Student.toString(s2));
        System.out.println(Student.toString(s3));
        System.out.println(Student.toString(s4));

    }
}
