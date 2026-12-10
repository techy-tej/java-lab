// Q2: Complex class, overloading, pass by value, recursion, final constant
class Complex {
    final double PI = 3.14159;      // final constant
    double real, imag;

    Complex(double real, double imag) {
        this.real = real;           // 'this.real' = field, 'real' = parameter
        this.imag = imag;
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }

    // (a) add another Complex object
    Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }

    // (b) add two double values
    Complex add(double r, double i) {
        return new Complex(this.real + r, this.imag + i);
    }

    // Objects: the reference is copied, but it points to the SAME object,
    // so changing the fields inside the method is visible outside.
    static void swap(Complex a, Complex b) {
        double tr = a.real, ti = a.imag;
        a.real = b.real;  a.imag = b.imag;
        b.real = tr;      b.imag = ti;
    }

    // Primitives: only copies of the values are passed, so the
    // originals in main are NOT changed.
    static void swap(int a, int b) {
        int t = a;
        a = b;
        b = t;
        System.out.println("Inside swap(int,int): a=" + a + ", b=" + b);
    }

    // Recursive factorial
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
}

public class Q2 {
    public static void main(String[] args) {
        Complex c1 = new Complex(2, 3);
        Complex c2 = new Complex(4, 5);

        System.out.print("c1 = "); c1.display();
        System.out.print("c2 = "); c2.display();

        System.out.print("c1 + c2 = "); c1.add(c2).display();
        System.out.print("c1 + (1.5, 2.5) = "); c1.add(1.5, 2.5).display();

        // swap objects
        Complex.swap(c1, c2);
        System.out.println("After swap(Complex, Complex) -> values ARE swapped:");
        System.out.print("c1 = "); c1.display();
        System.out.print("c2 = "); c2.display();

        // swap primitives
        int x = 10, y = 20;
        Complex.swap(x, y);
        System.out.println("After swap(int, int) in main -> x=" + x + ", y=" + y + " (NOT swapped)");

        System.out.println("Factorial of 5 = " + Complex.factorial(5));
        System.out.println("Final constant PI = " + c1.PI);
    }
}
