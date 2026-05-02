package DemoOnSpring.DemoOnSpringS53;


import org.springframework.stereotype.Component;
@Component
public class AutowiredEngine {
String engineType;
void start()
{
	System.out.println("Engine started");
}
void tyoeOfEngine(String type)
{
	this.engineType=type;
}
}

