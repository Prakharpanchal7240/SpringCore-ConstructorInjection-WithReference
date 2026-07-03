package springcore.constructor_inj_with_refrence;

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
        ApplicationContext context = new ClassPathXmlApplicationContext("com/configuration/application-context.xml");
        
        Patient bean = context.getBean("patient", Patient.class);
        
        System.out.println(bean);
    
    }
}
