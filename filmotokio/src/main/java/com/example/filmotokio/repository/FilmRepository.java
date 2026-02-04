package com.example.filmotokio.repository;

import com.example.filmotokio.domain.Film;
import com.example.filmotokio.domain.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {

    // Buscar filmes por título
    List<Film> findByTitleContainingIgnoreCase(String title);

    // Buscar filmes não migrados (para o processo batch)
    List<Film> findByMigratedFalse();

    // Contar filmes não migrados
    long countByMigratedFalse();

    // Buscar filmes por diretor
    List<Film> findByDirector(Person director);

    // Buscar filmes por ano
    List<Film> findByYear(Integer year);

    // Buscar últimos filmes criados
    List<Film> findTop10ByOrderByCreatedAtDesc();
}
