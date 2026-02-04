package com.example.filmotokio.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public  String handleException(Exception ex, HttpServletRequest request, Model model){
        logger.error("Erro capturado: {} na URL: {}", ex.getMessage(), request.getRequestURL(), ex);

        model.addAttribute("error", ex.getMessage());
        model.addAttribute("url", request.getRequestURL());

        return "error";
    }
    @ExceptionHandler(RuntimeException.class)
    public  String handleRuntimeException(RuntimeException ex, HttpServletRequest request, Model model){
        logger.error("RuntimeException capturada: {} na URL: {}", ex.getMessage(), request.getRequestURL(), ex);

        model.addAttribute("error", ex.getMessage());
        model.addAttribute("url", request.getRequestURL());

        return "error";
    }
}
