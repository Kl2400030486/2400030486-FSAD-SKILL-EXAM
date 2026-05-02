package DemoOnSpring.DemoOnSpringS53;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
    	//To load the XML file
    	ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
    	//Get Employee1 bean
    	Employee1 e1 = (Employee1)context.getBean("emp1Bean");
    	System.out.println(e1);
}
}
}
