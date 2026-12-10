import java.util.Scanner;

// Checked exception (extends Exception)
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}

// Unchecked exception (extends RuntimeException)
class InvalidEmailException extends RuntimeException {
    InvalidEmailException(String msg) {
        super(msg);
    }
}

// Exception used for chaining
class ServiceException extends Exception {
    ServiceException(String msg, Throwable cause) {
        super(msg, cause);
    }
}

public class Q8 {
    static void validate(String name, int age, String email) throws InvalidAgeException {
        if (age < 18 || age > 60) {
            throw new InvalidAgeException("Age must be between 18 and 60");
        }
        int at = email.indexOf('@');
        if (at == -1 || email.indexOf('.', at) == -1) {
            throw new InvalidEmailException("Email must contain '@' and a '.' after it");
        }
        System.out.println("Valid details for " + name);
    }

    // Low-level method
    static int divide(int a, int b) {
        return a / b;               // throws ArithmeticException if b == 0
    }

    // Service-level method wraps the low-level exception
    static void service() throws ServiceException {
        try {
            divide(10, 0);
        } catch (ArithmeticException e) {
            throw new ServiceException("Service failed", e);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        try {
            validate(name, age, email);
        } catch (InvalidAgeException e) {
            System.out.println("Checked exception: " + e.getMessage());
        } catch (InvalidEmailException e) {
            System.out.println("Unchecked exception: " + e.getMessage());
        }

        // Exception chaining
        try {
            service();
        } catch (ServiceException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Original cause: " + e.getCause());
        }
    }
}
