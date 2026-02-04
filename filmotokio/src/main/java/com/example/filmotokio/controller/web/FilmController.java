package com.example.filmotokio.controller.web;

import com.example.filmotokio.domain.Film;
import com.example.filmotokio.domain.Person;
import com.example.filmotokio.domain.Review;
import com.example.filmotokio.domain.User;
import com.example.filmotokio.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/film")
public class FilmController {

    private static final Logger logger = LoggerFactory.getLogger(FilmController.class);

    @Autowired
    private FilmService filmService;

    @Autowired
    private PersonService personService;

    @Autowired
    private ScoreService scoreService;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private UserService userService;

    @GetMapping("/new")
    public String showNewFilmForm(Model model) {
        List<Person> persons = personService.findAll();
        model.addAttribute("persons", persons);
        model.addAttribute("film", new Film());
        return "new-film";
    }

    @PostMapping("/save")
    public String saveFilm(
            @RequestParam String title,
            @RequestParam(required = false) String synopsis,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) Integer duration,
            @RequestParam(required = false) Long directorId,
            @RequestParam(required = false) Set<Long> actorIds,
            @RequestParam(required = false) Set<Long> screenwriterIds,
            @RequestParam(required = false) Set<Long> musicianIds,
            @RequestParam(required = false) MultipartFile poster,
            RedirectAttributes redirectAttributes) {
        try {
            Film film = filmService.createFilm(
                    title, synopsis, year, duration,
                    directorId, actorIds, screenwriterIds, musicianIds, poster
            );
            logger.info("Filme criado com sucesso: {}", title);
            redirectAttributes.addFlashAttribute("success", "Filme criado com sucesso!");

            return "redirect:/film/" + film.getId();


        } catch (IOException e) {
            logger.error("Erro ao fazer upload do poster: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Erro ao fazer upload do poster");
            return "redirect:/film/new";
        } catch (Exception e) {
            logger.error("Erro ao criar o filme: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Erro ao criar o filme: " + e.getMessage());
            return "redirect:/film/new";
        }
    }

    @GetMapping("/search")
    public String showSearchForm(Model model) {
        return "search-film";
    }

    @GetMapping("/search-results")
    public String searchFilms(@RequestParam String title, Model model) {
        logger.info("Buscando filmes com o titulo: {}", title);

        List<Film> films = filmService.search(title);
        model.addAttribute("films", films);
        model.addAttribute("searchTerm", title);

        return "searched-film";
    }

    @GetMapping("/{id}")
    public String showFilm(@PathVariable Long id, Model model, @AuthenticationPrincipal UserDetails userDetails) {
        try {
            Film film = filmService.findById(id);
            model.addAttribute("film", film);

            List<Review> reviews = reviewService.findByFilm(id);
            model.addAttribute("reviews", reviews);

            Double avaregeScore = scoreService.getAverageScore(id);
            model.addAttribute("averageScore", avaregeScore != null ? avaregeScore : 0.0);

            if (userDetails != null) {
                User user = userService.findByUsername(userDetails.getUsername())
                        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

                boolean hasScored = scoreService.userHasScored(id, user.getId());
                model.addAttribute("hasScored", hasScored);

                boolean hasReviewed = reviewService.UserHasReviewed(id, user.getId());
                model.addAttribute("hasReviewed", hasReviewed);

                model.addAttribute("userId", user.getId());

            }
            return "film";
        } catch (Exception e) {
            logger.error("Erro ao buscar filme: {}", e.getMessage());
            model.addAttribute("error", "filme não encontrado");
            return "error";
        }
    }

    @PostMapping("/{id}/score")
    public String addScore(@PathVariable Long id, @RequestParam Integer score, @AuthenticationPrincipal UserDetails userDetails, RedirectAttributes redirectAttributes) {
try {
   User user = userService.findByUsername(userDetails.getUsername())
           .orElseThrow(()-> new RuntimeException("Usuário não encontrado"));

   scoreService.addScore(id, user.getId(),score);

   logger.info("Pontuaçãp adicionada ao filme {} pelo usuário {}", id, user.getUsername());
   redirectAttributes.addFlashAttribute("success", "Pontuação adicionada com sucesso");

} catch (Exception e) {
    logger.error("Erro ao adicionar pontuação: {}", e.getMessage());
    redirectAttributes.addFlashAttribute("error", e.getMessage());
}
        return "redirect:/film/" + id;
    }
}
