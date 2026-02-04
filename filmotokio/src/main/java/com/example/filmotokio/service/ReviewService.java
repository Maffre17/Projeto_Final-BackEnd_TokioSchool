package com.example.filmotokio.service;

import com.example.filmotokio.domain.Film;
import com.example.filmotokio.domain.Review;
import com.example.filmotokio.domain.User;
import com.example.filmotokio.repository.FilmRepository;
import com.example.filmotokio.repository.ReviewRepository;
import com.example.filmotokio.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private UserRepository userRepository;

    public Review addReview(Long filmId, Long userId, String title, String content) {
        if (reviewRepository.existsByFilmIdAndUserId(filmId, userId)) {
            throw new RuntimeException("Você já fez uma crítica deste filme!");
        }
        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Review review = new Review();
        review.setFilm(film);
        review.setUser(user);
        review.setTitle(title);
        review.setContent(content);

        return reviewRepository.save(review);
    }

    public boolean UserHasReviewed(Long fimlId, Long userId) {
        return reviewRepository.existsByFilmIdAndUserId(fimlId, userId);
    }
    public List<Review> findByFilm(Long filmId){
        return  reviewRepository.findByFilmIdOrderByCreatedAtDesc(filmId);
    }
    public List<Review> findByUser(Long userId){
        return  reviewRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
