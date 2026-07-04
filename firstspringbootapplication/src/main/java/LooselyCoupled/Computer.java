package LooselyCoupled;

public class Computer {
    Machine m;

    public Computer(Machine m) {
        this.m = m;
    }

    public void display() {
        m.display();
    }
}
