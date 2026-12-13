package edu.uws.ii.projekt_1.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.FutureOrPresent;


import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Tort {

    private Long id;

    @NotBlank
    @Size(min = 3, max = 50)
    private String nazwa;

    @NotNull
    @FutureOrPresent
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate oczekiwanie;

    @NotNull
    @Positive
    @NumberFormat(pattern = "#0.00")
    private Float cena;

    private Boolean bestseller = false;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate data = LocalDate.now();

    public Tort(Long id, String nazwa, LocalDate oczekiwanie, Float cena, Boolean bestseller) {
        this.id = id;
        this.nazwa = nazwa;
        this.oczekiwanie = oczekiwanie;
        this.cena = cena;
        this.bestseller = bestseller;
    }
}