package learn.phase2.AnnotationConfig;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class onetimepayment implements PaymentType{

	public void processPayment() {
		System.out.println("Making one time payment");
		
	}

}
