package SpringbootJwtSecurityTest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/admin/welcome")
    public String adminWelcome() {
        return "Welcome Admin — Access granted!";
    }
}
