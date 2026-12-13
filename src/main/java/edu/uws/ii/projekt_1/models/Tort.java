package edu.uws.ii.projekt_1.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import jakarta.persistence.*;
import jdk.jshell.Snippet;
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
@Entity @Table(name="Torty")
public class Tort {

    @Id
    private Long id;

    @NotBlank
    @Size(min = 3, max = 50)
    @Column(name="nazwa", nullable=false)
    private String nazwa;

    @NotNull
    @FutureOrPresent
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name="data_oczekiwania", nullable=false)
    private LocalDate oczekiwanie;

    @NotNull
    @Positive
    @NumberFormat(pattern = "#0.00")
    @Column(name="cena", nullable=false)
    private Float cena;

    @Column(name="czy_bestseller")
    private Boolean bestseller = false;

    @ManyToOne
    @JoinColumn(name = "status")
    private Tort status;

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