package com.example.filmotokio.service;

import com.example.filmotokio.domain.Film;
import com.example.filmotokio.domain.Score;
import com.example.filmotokio.domain.User;
import com.example.filmotokio.repository.FilmRepository;
import com.example.filmotokio.repository.ScoreRepository;
import com.example.filmotokio.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ScoreService {

    @Autowired
    private ScoreRepository scoreRepository;

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private UserRepository userRepository;

    public Score addScore(Long filmId, Long userId, Integer value) {
        if (scoreRepository.existsByFilmIdAndUserId(filmId, userId)) {
            throw new RuntimeException("Você já pontuou este filme!");
        }
        Film film = filmRepository.findById(filmId)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Score score = new Score();
        score.setFilm(film);
        score.setUser(user);
        score.setValue(value);

        return scoreRepository.save(score);
    }

    public boolean userHasScored(Long filmid, Long userId) {
        return scoreRepository.existsByFilmIdAndUserId(filmid, userId);
    }

    public Double getAverageScore(Long filmId) {
        return scoreRepository.findAverageScoreByFilmId(filmId);
    }

    public List<Score> findByFilm(Long filmId) {
        return scoreRepository.findByFilmId(filmId);
    }
}
