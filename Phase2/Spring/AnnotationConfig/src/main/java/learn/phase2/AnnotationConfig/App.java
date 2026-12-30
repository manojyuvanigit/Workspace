package learn.phase2.AnnotationConfig;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(configuration.class);
        
        User user = context.getBean(User.class);
        user.makePayment();
    }
}
