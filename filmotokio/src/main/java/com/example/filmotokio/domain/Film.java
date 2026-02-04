package com.example.filmotokio.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "films")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(name = "year")
    private Integer year;

    @Column(name = "duration")
    private Integer duration;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String synopsis;

    @Column(name = "poster_path", length = 500)
    private String posterPath;



    // Relação ManyToOne - Diretor
    @ManyToOne
    @JoinColumn(name = "director_id")
    private Person director;

    // Relação ManyToMany - Atores
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "film_actors",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "person_id")
    )
    private Set<Person> actors = new HashSet<>();

    // Roteiristas (Many to Many)
    @ManyToMany
    @JoinTable(
            name = "film_screenwriters",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "screenwriter_id")
    )
    private Set<Person> screenwriters = new HashSet<>();

    // Músicos (Many to Many)
    @ManyToMany
    @JoinTable(
            name = "film_musicians",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "musician_id")
    )
    private Set<Person> musicians = new HashSet<>();

    // Relação OneToMany - Reviews
    @OneToMany(mappedBy = "film", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Review> reviews = new HashSet<>();

    @OneToMany(mappedBy = "film", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Score> scores = new HashSet<>();

    // Para o processo batch
    @Column
    private Boolean migrated = false;

    @Column(name = "migration_date")
    private LocalDateTime migrationDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    // Metodo auxiliar para calcular média de pontuações
    @Transient
    public Double getAverageScore() {
        if (scores == null || scores.isEmpty()) {
            return 0.0;
        }
        return scores.stream()
                .mapToInt(Score::getValue)
                .average()
                .orElse(0.0);
    }
}
