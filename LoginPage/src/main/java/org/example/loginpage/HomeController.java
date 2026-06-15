package org.example.loginpage;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public String home(Authentication authentication) {
        System.out.println(authentication.getName());
        return "home";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String admin(Authentication authentication) {
        return "admin";
    }

    @GetMapping("/create-user")
    @PreAuthorize("hasRole('ADMIN')")
    public String createUser(Authentication authentication) {
        return "createUser";
    }

}
