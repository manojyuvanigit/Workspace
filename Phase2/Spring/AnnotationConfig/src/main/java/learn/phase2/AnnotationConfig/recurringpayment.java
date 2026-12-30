package learn.phase2.AnnotationConfig;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class recurringpayment implements PaymentType {

	public void processPayment() {
		System.out.println("Making recurring payment");
		
	}

}
