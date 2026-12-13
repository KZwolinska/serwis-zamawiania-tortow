package edu.uws.ii.projekt_1.models;

import java.time.LocalDate;

public class Tort {

    private Long id;
    private String nazwa;
    private LocalDate oczekiwanie;
    private Float cena;
    private Boolean bestseller;
    private LocalDate data = LocalDate.now();

    // Konstruktor bezargumentowy
    public Tort() {
    }

    // Konstruktor z argumentami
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