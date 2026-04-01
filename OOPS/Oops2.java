public class Oops2 {

    public static void main(String[] args) {

        int[] marks = {80, 85, 90};

        // Original object
        Student original = new Student("Samir", 54, marks);

        // Shallow copy object
        Student shallowCopy = new Student(original);

        // Deep copy object
        Student deepCopy = new Student(original, true);

        // Modify shallow copy
        shallowCopy.marks[0] = 40;

        // Modify deep copy
        deepCopy.marks[1] = 60;

        System.out.println("Original marks:");
        original.printMarks();

        System.out.println("Shallow Copy marks:");
        shallowCopy.printMarks();

        System.out.println("Deep Copy marks:");
        deepCopy.printMarks();
    }
}

class Student {
    String name;
    int roll;
    int[] marks;

    // Parameterized constructor
    Student(String name, int roll, int[] marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    // 🔹 Shallow Copy Constructor
    Student(Student s) {
        this.name = s.name;
        this.roll = s.roll;
        this.marks = s.marks; // same reference
    }

    // 🔹 Deep Copy Constructor
    Student(Student s, boolean deepCopy) {
        this.name = s.name;
        this.roll = s.roll;

        this.marks = new int[s.marks.length];
        for (int i = 0; i < s.marks.length; i++) {
            this.marks[i] = s.marks[i];
        }
    }

    void printMarks() {
        for (int m : marks) {
            System.out.print(m + " ");
        }
        System.out.println();
    }
}
