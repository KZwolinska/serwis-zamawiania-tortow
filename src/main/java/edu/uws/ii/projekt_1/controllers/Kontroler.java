package edu.uws.ii.projekt_1.controllers;

import edu.uws.ii.projekt_1.models.Tort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
@Controller
public class Kontroler {
    @GetMapping("/tort")
    public String wyswietlTort(Model model) {

        Tort tort = new Tort(
                1L,
                "beza",
                LocalDate.of(2026, 12, 12),
                120.99f,
                true
        );
        model.addAttribute("tort", tort);
        return "tort";
    }
}