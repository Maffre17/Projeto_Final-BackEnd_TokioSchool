package com.example.filmotokio.service;

import com.example.filmotokio.domain.Film;
import com.example.filmotokio.domain.Person;
import com.example.filmotokio.repository.FilmRepository;
import com.example.filmotokio.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private PersonRepository personRepository;

    public Film save(Film film) {
        return filmRepository.save(film);
    }

    public Film findById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado: " + id));
    }

    public List<Film> findAll() {
        return filmRepository.findAll();
    }

    public List<Film> search(String title) {
        if (title == null || title.trim().isEmpty()) {
            return filmRepository.findAll();
        }
        return filmRepository.findByTitleContainingIgnoreCase(title);
    }

    public Film createFilm(String title, String synopsis, Integer year, Integer duration,
                          Long directorId, Set<Long> actorIds, Set<Long> screenwriterIds,
                          Set<Long> musicianIds, MultipartFile posterFile) throws IOException {
        Film film = new Film();
        film.setTitle(title);
        film.setSynopsis(synopsis);
        film.setYear(year);
        film.setDuration(duration);

        if (directorId != null) {
            Person director = personRepository.findById(directorId)
                    .orElseThrow(() -> new RuntimeException("Diretor não encontrado"));
            film.setDirector(director);
        }
        if (actorIds != null && !actorIds.isEmpty()) {
            Set<Person> actors = new HashSet<>(personRepository.findAllById(actorIds));
            film.setActors(actors);
        }
        if (screenwriterIds != null && !screenwriterIds.isEmpty()) {
            Set<Person> screenwriters = new HashSet<>(personRepository.findAllById(screenwriterIds));
            film.setScreenwriters(screenwriters);
        }
        if (musicianIds != null && !musicianIds.isEmpty()) {
            Set<Person> musicians = new HashSet<>(personRepository.findAllById(musicianIds));
            film.setMusicians(musicians);
        }
        if (posterFile != null && !posterFile.isEmpty()) {
            String posterPath = savePoster(posterFile);
            film.setPosterPath(posterPath);
        }
        return filmRepository.save(film);
    }

    private String savePoster(MultipartFile file) throws IOException {
        String uploadDir = "uploads/posters";
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        String fileName = System.currentTimeMillis() + "-" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);

        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        return "/" + uploadDir + "/" + fileName;
    }
    public void  delete(Long id){
        filmRepository.deleteById(id);
    }
    public List<Film> findNonMigratedFilms(){
        return filmRepository.findByMigratedFalse();
    }
    public  long countNonMigratedFilms(){
        return  filmRepository.countByMigratedFalse();
    }
}
