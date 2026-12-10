// Q4: Field hiding vs method overriding
class Animal {
    String name = "Animal";

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    String name = "Dog";            // hides Animal's name

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Q4 {
    public static void main(String[] args) {
        Animal a = new Dog();

        System.out.println(a.name);         // fields use the REFERENCE type -> Animal
        a.sound();                          // methods use the OBJECT type   -> Dog barks
        System.out.println(((Dog) a).name); // cast to Dog -> Dog
    }
}
