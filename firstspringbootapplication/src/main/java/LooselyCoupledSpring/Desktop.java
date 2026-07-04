package LooselyCoupledSpring;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Machines {

    @Override
    public void display() {
        System.out.println("desktop");
    }

}
