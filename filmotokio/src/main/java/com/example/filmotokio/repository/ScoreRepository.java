package com.example.filmotokio.repository;

import com.example.filmotokio.domain.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {

    // Verificar se o usuário já pontuou um filme
    boolean existsByFilmIdAndUserId(Long filmId, Long userId);

    // Buscar pontuação de um usuário em um filme específico
    Optional<Score> findByFilmIdAndUserId(Long filmId, Long userId);

    // Buscar todas as pontuações de um filme
    List<Score> findByFilmId(Long filmId);

    // Buscar todas as pontuações de um usuário
    List<Score> findByUserId(Long userId);

    // Calcular média de pontuações de um filme
    @Query("SELECT AVG(s.value) FROM Score s WHERE s.film.id = :filmId")
    Double findAverageScoreByFilmId(@Param("filmId") Long filmId);
}
