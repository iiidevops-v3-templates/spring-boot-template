package com.example.app;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** The example page, with src/main/resources/templates/index.html. */
@Controller
public class HomeController {

    @GetMapping("/")
    public String index(@RequestParam(defaultValue = "") String name, Model model) {
        model.addAttribute("name", name);
        return "index";
    }
}
