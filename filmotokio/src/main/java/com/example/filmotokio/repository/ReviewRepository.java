package com.example.filmotokio.repository;

import com.example.filmotokio.domain.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Verificar se o usuário já fez review de um filme
    boolean existsByFilmIdAndUserId(Long filmId, Long userId);

    // Buscar review de um usuário em um filme específico
    Optional<Review> findByFilmIdAndUserId(Long filmId, Long userId);

    // Buscar todas as reviews de um filme
    List<Review> findByFilmIdOrderByCreatedAtDesc(Long filmId);

    // Buscar todas as reviews de um usuário
    List<Review> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Buscar últimas reviews criadas
    List<Review> findTop10ByOrderByCreatedAtDesc();

}
