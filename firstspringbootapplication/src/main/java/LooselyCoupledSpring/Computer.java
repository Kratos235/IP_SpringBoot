package LooselyCoupledSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Computer {

    Machines m;

    @Autowired
    Computer(@Qualifier("laptop") Machines m) {
        this.m = m;
    }

    public void display() {
        System.out.print("My computer is ");
        m.display();
    }

}
