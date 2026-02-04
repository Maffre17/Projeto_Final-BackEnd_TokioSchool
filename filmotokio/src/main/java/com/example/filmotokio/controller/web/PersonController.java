package com.example.filmotokio.controller.web;

import com.example.filmotokio.domain.Person;
import com.example.filmotokio.service.PersonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/person")
public class PersonController {

    private static final Logger logger = LoggerFactory.getLogger(PersonController.class);

    @Autowired
    private PersonService personService;

    @GetMapping("/new")
    public String showNewPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "new-person";
    }

    @PostMapping("/save")
    public String saveperson(@RequestParam String name, @RequestParam(required = false) String birthdate, @RequestParam(required = false) String biography, RedirectAttributes redirectAttributes) {

        try {
            Person person = new Person();
            person.setName(name);

            if (birthdate != null && !birthdate.isEmpty()) {
                person.setBirthdate(LocalDate.parse(birthdate));
            }
            person.setBiography(biography);
            personService.save(person);
            logger.info("Pessoa criada com sucesso: {}", name);
            redirectAttributes.addFlashAttribute("success", "Pessoa criada com sucesso!");

            return "redirect:/person/new";
        } catch (Exception e) {
            logger.error("Erro ao criar pessoa: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Erro ao criar pessoa: " + e.getMessage());
            return "redirect:/person/new";
        }
    }

    @GetMapping("/list")
    public String listPersons(Model model) {
        List<Person> persons = personService.findAll();
        model.addAttribute("persons", persons);
        return "person-list";
    }
}
