// Q5: Order of execution: static block, instance block, constructor
class Student {
    static int count = 0;           // static variable

    static {                        // runs ONCE when the class is loaded
        System.out.println("Static block executed");
    }

    {                               // runs before the constructor, for EVERY object
        System.out.println("Instance initializer block executed");
    }

    Student() {
        count++;
        System.out.println("Constructor executed, count = " + count);
    }

    // Overloaded static methods
    static void showInfo(int a) {
        System.out.println("showInfo(int): " + a);
    }
    static void showInfo(String s) {
        System.out.println("showInfo(String): " + s);
    }
    static void showInfo(int a, double b) {
        System.out.println("showInfo(int, double): " + a + ", " + b);
    }

    // Overloaded non-static methods
    void display() {
        System.out.println("display(): no parameters");
    }
    void display(String name) {
        System.out.println("display(String): " + name);
    }
    void display(String name, int age) {
        System.out.println("display(String, int): " + name + ", " + age);
    }
}

public class Q5 {
    public static void main(String[] args) {
        System.out.println("main started");

        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        Student.showInfo(10);
        Student.showInfo("Hello");
        Student.showInfo(5, 2.5);

        s1.display();
        s2.display("Ravi");
        s3.display("Asha", 20);

        /* EXPLANATION OF OUTPUT:
         1. "main started" prints first. The Student class is not loaded yet.
         2. At the first 'new Student()', the class is loaded and the static block
            runs ONCE ("Static block executed").
         3. For every object: instance initializer block runs first, then the
            constructor. So the pair of lines repeats 3 times, and count goes 1, 2, 3.
         4. Overloaded methods: the compiler picks the version that matches the
            number and types of the arguments.
        */
    }
}
