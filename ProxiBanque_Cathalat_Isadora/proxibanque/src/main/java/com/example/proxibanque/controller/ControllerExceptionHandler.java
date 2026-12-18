package com.example.proxibanque.controller;

import com.example.proxibanque.exception.ClientNonFortuneException;
import com.example.proxibanque.exception.CompteDejaExistantException;
import com.example.proxibanque.exception.ConseillerCompletException;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.exception.SoldeInsuffisantException;
import com.example.proxibanque.exception.VirementInvalideException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ProblemDetail handleValidationException(MethodArgumentNotValidException e) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.UNPROCESSABLE_CONTENT,
                "Validation Error"
        );

        Map<String, String> errors = e.getBindingResult().getFieldErrors().stream()
                .collect(
                        Collectors.toMap(
                                FieldError::getField,
                                FieldError::getDefaultMessage,
                                (premier, second) -> premier
                        )
                );

        problemDetail.setProperty("errors", errors);
        return problemDetail;
    }

    @ExceptionHandler(RessourceIntrouvableException.class)
    ProblemDetail handleNotFound(RessourceIntrouvableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler({ConseillerCompletException.class, CompteDejaExistantException.class})
    ProblemDetail handleConflict(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler({SoldeInsuffisantException.class, VirementInvalideException.class})
    ProblemDetail handleRegleMetier(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
    }

    @ExceptionHandler(ClientNonFortuneException.class)
    ProblemDetail handleNonFortune(ClientNonFortuneException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN, e.getMessage());
    }
}
