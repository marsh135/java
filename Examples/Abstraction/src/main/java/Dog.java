public class Dog {
    private String name;   // instance variable
    private int age;       // instance variable
    public static int dogCount = 0; //class variable to keep track of how many dogs
    /**
     * @param name: The name of the dog
     * @param a: The age of the dog
    */
    public Dog(String n, int a) {
        name = n;
        age = a;
        dogCount++; //increment the static counter everytime a dog is created
    }

    public void speak() {
        System.out.println(name + " says: Woof!");
    }
}
