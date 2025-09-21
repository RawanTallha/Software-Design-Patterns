// Rawan Hussain Tallha
// 2211116

//  Exercise 1: Implementing Interfaces
interface Drawable {
    void draw();
}

class Circle implements Drawable {
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Square implements Drawable {
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

// Exercise 2: Inheritance and Polymorphism
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car started");
    }
}

class Bicycle extends Vehicle {
    @Override
    void start() {
        System.out.println("Bicycle started");
    }
}

// Exercise 3: Abstract Classes
abstract class Employee {
    abstract double calculateSalary(double salary);
}

class Manager extends Employee {
    @Override
    double calculateSalary(double salary) {
        return salary * 10;
    }
}

class Developer extends Employee {
    @Override
    double calculateSalary(double salary) {
        return salary * 5;
    }
}

// Exercise 4: Overloading and Overriding
class MathOperations {
    // Overloaded method
    double add(double a, double b) {
        return a + b;
    }

    // Overloaded method
    double sub(double a, double b) {
        return a - b;
    }

    // Overloaded method
    double multiply(double a, double b) {
        return a * b;
    }
}

class AdvancedMathOperations extends MathOperations {
    // Overriding method
    @Override
    double multiply(double a, double b) {
        return super.multiply(a, b);
    }
}

// Exercise 5: Object Declared Type and Concrete Type
class Animal {
    String sound() {
        return "Animal makes a sound";
    }
}

class Lion extends Animal {
    @Override
    String sound() {
        return "Lion roars";
    }
}

class Elephant extends Animal {
    @Override
    String sound() {
        return "Elephant trumpets";
    }
}

class Monkey extends Animal {
    @Override
    String sound() {
        return "Monkey chatters";
    }
}

// Demonstration class
public class Lab1 {
    public static void main(String[] args) {

        // Exercise 1
        Circle circle = new Circle();
        circle.draw();
        Square square = new Square();
        square.draw();

        // Exercise 2
        Vehicle vehicles[] = { new Car(), new Bicycle() };
        // invoking the start method on each instance
        for (Vehicle v : vehicles) {
            v.start(); // polymorphic call
        }

        // Exercise 3
        Employee manager = new Manager();
        Employee developer = new Developer();
        System.out.println("Manager Salary: " + manager.calculateSalary(3000));
        System.out.println("Developer Salary: " + developer.calculateSalary(2000));

        // Exercise 4
        MathOperations mathOps = new MathOperations();
        AdvancedMathOperations advMathOps = new AdvancedMathOperations();
        System.out.println("Addition: " + mathOps.add(5, 3));
        System.out.println("Subtraction: " + mathOps.sub(5, 3));
        System.out.println("Multiplication: " + advMathOps.multiply(5, 3));

        // Exercise 5
        Animal lion = new Lion();
        Animal elephant = new Elephant();
        Animal monkey = new Monkey();
        System.out.println("animal sound: " + lion.sound());
        System.out.println("animal sound: " + elephant.sound());
        System.out.println("animal sound: " + monkey.sound());
    }
}