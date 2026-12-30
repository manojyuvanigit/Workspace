package learn.phase2.SampleMaven;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle{
	
	@Autowired
	Tyre tyre;
	
	public void drive() {
		System.out.println("Car Drive");
		System.out.println(tyre.toString());
	}
}
