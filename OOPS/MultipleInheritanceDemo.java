// Interface 1
interface Printable {
    void print();
}

// Interface 2
interface Scannable {
    void scan();
}

// Class implementing multiple interfaces
class PrinterMachine implements Printable, Scannable {

    public void print() {
        System.out.println("Printing document");
    }

    public void scan() {
        System.out.println("Scanning document");
    }
}

// Main class
public class MultipleInheritanceDemo {

    public static void main(String[] args) {

        PrinterMachine pm = new PrinterMachine();
        pm.print();
        pm.scan();
    }
}

