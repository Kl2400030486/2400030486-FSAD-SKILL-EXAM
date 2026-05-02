package DemoOnSpring.DemoOnSpringS53;

public class Car {
	Engine engineOb;

	public Car(Engine engineOb) {
		super();
		this.engineOb = engineOb;
	}

	public Engine getEngineOb() {
		return engineOb;
	}

	public void setEngineOb(Engine engineOb) {
		this.engineOb = engineOb;
	}
	void displayEngineType()
	{
		System.out.println("Type of car engine is " +engineOb.getEnginetype());
	}
	
	
	
}