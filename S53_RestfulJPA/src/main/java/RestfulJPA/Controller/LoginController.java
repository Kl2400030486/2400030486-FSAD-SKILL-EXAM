package RestfulJPA.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/auth")
public class LoginController {

@PostMapping("/Login")
public String login(@RequestBody LoginRequest request) {

    if(request.getUsername().equals("admin") &&
       request.getPassword().equals("1234")) {
        return "Login Success";
    }
    else {
        return "Invalid Credentials";
    }
}
}