package edu.uws.ii.projekt_1.controllers;

import edu.uws.ii.projekt_1.models.Tort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class Kontroler {

    private static List<Tort> listaTortow;

    static {

        listaTortow = new ArrayList<>();

        Tort tort = new Tort(
                1L,
                "Beza",
                LocalDate.of(2026, 12, 20),
                120.99f,
                true
        );

        listaTortow.add(tort);

        tort = new Tort(
                2L,
                "Czekoladowy",
                LocalDate.of(2026, 12, 22),
                180.00f,
                false
        );

        listaTortow.add(tort);

        tort = new Tort(
                3L,
                "Malinowy",
                LocalDate.of(2026, 12, 23),
                150.00f,
                true
        );

        listaTortow.add(tort);
    }

    @GetMapping("/tort")
    public String wyswietlTort(Model model) {

        Tort tort = new Tort(
                1L,
                "Beza",
                LocalDate.of(2026, 12, 20),
                120.99f,
                true
        );

        model.addAttribute("tort", tort);

        return "tort";
    }

    @GetMapping("/torty")
    public String wyswietlListeTortow(Model model) {

        model.addAttribute("torty", listaTortow);

        return "listaTortow";
    }
}