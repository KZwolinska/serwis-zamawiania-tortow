package edu.uws.ii.projekt_1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class GlownyKontroler
{
    @GetMapping("/")
    public String index() {
        return "index";
    }
}

