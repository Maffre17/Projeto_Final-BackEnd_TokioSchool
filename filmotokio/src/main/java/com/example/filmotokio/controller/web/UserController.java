package com.example.filmotokio.controller.web;

import com.example.filmotokio.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @GetMapping("/registro")
    public String showRegistrationForm(Model model) {
        return "registro";
    }

    @PostMapping("/registro")
    public String registerUser(@RequestParam String username, @RequestParam String email, @RequestParam String password, @RequestParam(required = false) String role, RedirectAttributes redirectAttributes, @AuthenticationPrincipal UserDetails userDetails) {
        try {
            String roleName = "ROLE_USER";
            if (userDetails != null && role != null && !role.isEmpty()) {
                roleName = role;
            }
            userService.registerUser(username,email,password,roleName);

            logger.info("Usuário registrado com sucesso: {}", username);
            redirectAttributes.addFlashAttribute("success", "Usuário registrado com sucesso!");

            if (userDetails==null){
                return "redirect:/login";
            }
            return "redirect:/index";
        } catch (Exception e) {
            logger.error("Erro ao registrar usuário: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/user/registro";
        }
    }
    @GetMapping("/new")
    public  String shoeCreateUserForm(Model model){
        return "registro";
    }
}
