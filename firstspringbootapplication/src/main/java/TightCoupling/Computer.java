package TightCoupling;

public class Computer {
    Laptop l;
    Desktop d;

    public Computer() {
        this.l = new Laptop();
        this.d = new Desktop();
    }

    public void display() {
        l.display();
        d.display();
    }
}
