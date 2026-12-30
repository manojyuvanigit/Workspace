package learn.phase2.AnnotationConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class User {
	
	@Autowired
	@Qualifier("onetimepayment")
	PaymentType payment;
	
	public void makePayment() {
		System.out.println("making a payment");
		payment.processPayment();
	}

}
