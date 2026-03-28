class Calculator {

    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

// Parent class
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class
class Dog extends Animal {

    // Method Overriding
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class
public class Oops3 {

    public static void main(String[] args) {

        // Method Overloading example
        Calculator calc = new Calculator();
        System.out.println("Addition of 2 numbers: " + calc.add(10, 20));
        System.out.println("Addition of 3 numbers: " + calc.add(10, 20, 30));
        System.out.println("Addition of double numbers: " + calc.add(10.5, 20.5));

        // Method Overriding example
        Animal a = new Animal();
        a.sound();

        Animal d = new Dog();
        d.sound();
    }
}
