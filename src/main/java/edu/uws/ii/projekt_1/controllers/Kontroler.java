package edu.uws.ii.projekt_1.controllers;

import edu.uws.ii.projekt_1.models.Tort;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;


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


    @GetMapping("/tortForm")
    public String showForm(
            @RequestParam(name = "id", required = false) Long id,
            Model model) {

        Tort tort = null;

        if (id == null) {

            tort = new Tort();

        } else {

            for (Tort element : listaTortow) {

                if (element.getId().equals(id)) {

                    tort = element;
                    break;
                }
            }

            if (tort == null) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nie znaleziono tortu"
                );
            }
        }

        model.addAttribute("tort", tort);

        return "tortForm";
    }


    @PostMapping("/tortForm")
    public String processForm(
            @Valid @ModelAttribute("tort") Tort tort,
            BindingResult result) {

        // Sprawdzenie błędów formularza

        if (result.hasErrors()) {

            return "tortForm";
        }


        // Dodawanie nowego tortu

        if (tort.getId() == null) {

            Long noweId = 1L;

            for (Tort element : listaTortow) {

                if (element.getId() >= noweId) {

                    noweId = element.getId() + 1;
                }
            }

            tort.setId(noweId);
            tort.setData(LocalDate.now());

            listaTortow.add(tort);


            // Edycja istniejącego tortu

        } else {

            boolean znaleziono = false;

            for (Tort element : listaTortow) {

                if (element.getId().equals(tort.getId())) {

                    element.setNazwa(tort.getNazwa());

                    element.setOczekiwanie(
                            tort.getOczekiwanie()
                    );

                    element.setCena(tort.getCena());

                    element.setBestseller(
                            tort.getBestseller()
                    );

                    znaleziono = true;

                    break;
                }
            }

            if (!znaleziono) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nie znaleziono tortu"
                );
            }
        }

        return "redirect:/torty";
    }
}