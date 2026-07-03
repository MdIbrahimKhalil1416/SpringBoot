package bd.edu.seu.hellospring.controller;


import bd.edu.seu.hellospring.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String login(Model model){

        model.addAttribute("user", new User());
        return "login";
    }

    @PostMapping("/login")
    public String dologin(Model model, @ModelAttribute("user") User user){
        IO.println("Email : " + user.getEmail());
        IO.println("Password : " + user.getPassword());

        return "login";
    }
}
