package RestfullWebservices.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@GetMapping("/get")
	public  String getData()
	{
		return "Today morning class is FSAD";
	}
	@GetMapping("/cse")
	public String cseDept()
	{
		return "Welcome to CSE department";
	}

}
