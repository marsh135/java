class Animal {
    void eat(String food) {
        System.out.println("Animal eats " + food);
    }
}

class Dog extends Animal {
    @Override
    void eat(String food) {
        super.eat(food); // call Animal’s version first
        System.out.println("Dog eats quickly!");
    }

    void bark() {
        System.out.println("Dog barks");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat("dog food");
    }
}


