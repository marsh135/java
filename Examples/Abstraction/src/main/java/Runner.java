public class Runner {
    public static void main(String[] args){
        Dog d1 = new Dog("Max", 3);
        Dog d2 =  new Dog("Buddy", 5);
        Dog d3 =  new Dog("Daisy", 8);

        d1.speak();
        d2.speak();
        d3.speak();
        System.out.println("Number of dogs: " + Dog.dogCount);
    }
}
