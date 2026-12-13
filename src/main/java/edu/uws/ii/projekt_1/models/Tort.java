package edu.uws.ii.projekt_1.models;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.NumberFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.FutureOrPresent;

import java.time.LocalDate;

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


    public Tort() {
    }


    public Tort(Long id, String nazwa,
                LocalDate oczekiwanie,
                Float cena, Boolean bestseller) {

        this.id = id;
        this.nazwa = nazwa;
        this.oczekiwanie = oczekiwanie;
        this.cena = cena;
        this.bestseller = bestseller;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }


    public LocalDate getOczekiwanie() {
        return oczekiwanie;
    }

    public void setOczekiwanie(LocalDate oczekiwanie) {
        this.oczekiwanie = oczekiwanie;
    }


    public Float getCena() {
        return cena;
    }

    public void setCena(Float cena) {
        this.cena = cena;
    }


    public Boolean getBestseller() {
        return bestseller;
    }

    public void setBestseller(Boolean bestseller) {
        this.bestseller = bestseller;
    }


    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}