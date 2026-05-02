package DemoOnSpring.DemoOnSpringS53;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.ApplicationContext;

@Configuration
@ComponentScan(basePackages="DemoOnSpring.DemoOnSpringS53")
class AppConfig{
	
}
public class AutowiredMainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
AutowiredCar c1=context.getBean(AutowiredCar.class);
c1.displayEngineType("Petrol");
c1.drive();
	}

}
