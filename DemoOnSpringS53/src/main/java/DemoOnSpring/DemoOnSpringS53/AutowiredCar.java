package DemoOnSpring.DemoOnSpringS53;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Component;
@Component
public class AutowiredCar {
	@Autowired//implements DI
	
AutowiredEngine engine;
void drive() {
	engine.start();//start method is invoked
	System.out.println("Car is running");
}
void displayEngineType(String type) {
	engine.tyoeOfEngine(type);//type of engine method is invoked
	System.out.println("Type of engine is "+engine.engineType);
	
}
}
