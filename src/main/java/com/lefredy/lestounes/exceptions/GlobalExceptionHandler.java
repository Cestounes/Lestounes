package com.lefredy.lestounes.exceptions;

import com.mongodb.MongoWriteException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.jsonwebtoken.security.SignatureException;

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
    @ExceptionHandler(DuplicateKeyException.class)
    public ProblemDetail handleDuplicateKeyException(DuplicateKeyException ex){
        Throwable cause = ex.getMostSpecificCause();

        if (cause instanceof MongoWriteException writeException) {
            return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, writeException.getError().getMessage());
        }
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "A value you have entered is already present in the DB");

    }
    @ExceptionHandler(SignatureException.class)
    public ProblemDetail handleJWTSignatureException(){
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "The jwt token was not signed by this application");
    }
}