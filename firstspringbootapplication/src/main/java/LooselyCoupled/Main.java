package LooselyCoupled;

public class Main {

    static void main() {
        Desktop d = new Desktop();
        Laptop l = new Laptop();

        Computer comp = new Computer(d);

        comp.display();
    }
}
