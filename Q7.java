// Q7: Constructor chaining in multilevel inheritance
class A {
    A(int x) {
        System.out.println("A constructor, x = " + x);
    }
    void show() {
        System.out.println("A.show()");
    }
}

class B extends A {
    B(int x) {
        super(x);
        System.out.println("B constructor");
    }
}

class C extends B {
    C(int x) {
        super(x);
        System.out.println("C constructor");
    }
    @Override
    void show() {
        super.show();
        System.out.println("C.show()");
    }
}

public class Q7 {
    public static void main(String[] args) {
        C obj = new C(7);
        obj.show();

        /* If B does not call super(x):
           Java automatically inserts super() (no-argument call) as the first line
           of B's constructor. But A has only A(int x), so there is no A().
           Result: compile-time error "constructor A in class A cannot be applied
           to given types".
        */
    }
}
