package learn.phase2.SampleMaven;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        
        Vehicle vehicle = (Vehicle) context.getBean("car");
        vehicle.drive();
        
        Tyre tyre = (Tyre) context.getBean("tyre");
        System.out.println(tyre.toString());
    }
}
