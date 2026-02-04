package com.example.filmotokio.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "persons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 100)
    private String nationality;

    @Column
    private java.time.LocalDate birthdate;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String biography;

   // Filmes dirigidos
    @OneToMany(mappedBy = "director")
    private Set<Film> filmsDirector = new HashSet<>();

    // Filmes como ator
    @ManyToMany(mappedBy = "actors")
    private Set<Film> filmsActor = new HashSet<>();

    // Filmes como roteirista
    @ManyToMany(mappedBy = "screenwriters")
    private Set<Film> filmsScreenwriter = new HashSet<>();

    // Filmes como músico
    @ManyToMany(mappedBy = "musicians")
    private Set<Film> filmsMusician = new HashSet<>();


}
