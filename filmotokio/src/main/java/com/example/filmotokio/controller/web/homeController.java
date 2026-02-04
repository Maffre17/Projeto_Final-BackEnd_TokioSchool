package com.example.filmotokio.controller.web;


import com.example.filmotokio.domain.Film;
import com.example.filmotokio.service.FilmService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class homeController {

    private static final Logger logger = LoggerFactory.getLogger(homeController.class);

    @Autowired
    private FilmService filmService;

    @GetMapping({"/", "/index"})
    public String index(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        logger.info("Acessando página inicial");

        if (userDetails != null) {
            model.addAttribute("username", userDetails.getUsername());
        }
        List<Film> recentFilms = filmService.findAll();
        model.addAttribute("films", recentFilms);
        return "index";
    }

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Usuário ou senha inválidos!");
        }
        return "login";
    }

}

