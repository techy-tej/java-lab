// Q3: Abstract class Employee with Manager and Developer
abstract class Employee {
    static int count = 0;           // counts employees created
    String name;
    double basic;

    Employee(String name, double basic) {
        this.name = name;
        this.basic = basic;
        count++;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Name: " + name + ", Basic: " + basic);
    }
}

class Manager extends Employee {
    Manager(String name, double basic) {
        super(name, basic);
    }

    double calculateSalary() {
        return basic + basic * 0.20;        // 20% allowance
    }
}

class Developer extends Employee {
    Developer(String name, double basic) {
        super(name, basic);
    }

    double calculateSalary() {
        return basic + basic * 0.10;        // 10% bonus
    }
}

public class Q3 {
    public static void main(String[] args) {
        Employee[] emp = new Employee[2];
        emp[0] = new Manager("Asha", 50000);
        emp[1] = new Developer("Ravi", 40000);

        for (Employee e : emp) {
            e.display();
            // calls Manager's or Developer's version at runtime
            System.out.println("Salary: " + e.calculateSalary());
        }
        System.out.println("Total employees created: " + Employee.count);
    }
}
