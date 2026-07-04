package LooselyCoupled;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Machine {

    public void display() {
        System.out.println("desktop");
    }
}
