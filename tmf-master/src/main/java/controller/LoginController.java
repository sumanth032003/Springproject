package controller;

import model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    	
    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    
    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {

     
        if ("admin".equals(username) && "admin123".equals(password)) {
            model.addAttribute("username", username);
            return "profile"; 
        } else {
            model.addAttribute("error", "Invalid Username/Password!");
            return "login"; 
        }
    }

   
    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }


    @PostMapping("/register")
    public String processRegister(@ModelAttribute("user") User user, Model model) {
   
        model.addAttribute("user", user);
        return "profile";
    }
}

