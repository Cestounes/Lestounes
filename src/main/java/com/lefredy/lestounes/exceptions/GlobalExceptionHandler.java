package com.lefredy.lestounes.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DocumentNotFoundException.class)
    public ProblemDetail handleDocumentNotFound() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, "Document introuvable");
    }

    @ExceptionHandler(AuthentificationUnSuccessfulException.class)
    public ProblemDetail handleAuthentificationUnSuccessful() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "Nom d'utilisateur ou mot de passe invalide");
    }
}