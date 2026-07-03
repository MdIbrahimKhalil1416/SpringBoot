package bd.edu.seu.hellospring.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dash")
    public String dashboard(Model model) {
        model.addAttribute("name", "Spring boot");
        model.addAttribute("message", "Never give up");
        return "dashboard";
    }

}
