// Q6: Overload resolution
public class Q6 {
    static void show(long a, long b) {
        System.out.println("long version");
    }
    static void show(double a, double b) {
        System.out.println("double version");
    }
    static void show(char a, char b) {
        System.out.println("char version");
    }

    public static void main(String[] args) {
        show(5, 5);       // int,int -> widened to long (closest match)
        show(5, 5.5);     // int,double -> only double fits
        show('A', 'B');   // exact match: char,char
        show('A', 5);     // char,int -> char version not possible (5 is int);
                          // long and double both fit, long is more specific
    }
}
