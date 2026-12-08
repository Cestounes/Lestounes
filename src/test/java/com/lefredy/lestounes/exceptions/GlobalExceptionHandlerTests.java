package com.lefredy.lestounes.exceptions;

import org.junit.jupiter.api.Test;
import org.springframework.http.ProblemDetail;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTests {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleDocumentNotFound_returns404() {
        ProblemDetail problem = handler.handleDocumentNotFound();

        assertEquals(404, problem.getStatus());
        assertEquals("Document introuvable", problem.getDetail());
    }

    @Test
    void handleAuthentificationUnSuccessful_returns401() {
        ProblemDetail problem = handler.handleAuthentificationUnSuccessful();

        assertEquals(401, problem.getStatus());
        assertEquals("Nom d'utilisateur ou mot de passe invalide", problem.getDetail());
    }
}