package com.mro.labprobes.ui;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ThymeleafController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("msg", "Frontend funcionando 🎉");
        return "index";
    }
}
