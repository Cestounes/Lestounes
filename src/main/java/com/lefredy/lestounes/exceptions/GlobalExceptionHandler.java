package com.lefredy.lestounes.exceptions;

import com.mongodb.MongoWriteException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.SignatureException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DocumentNotFoundException.class)
    public ProblemDetail handleDocumentNotFound(DocumentNotFoundException ex) {
        log.warn("Document introuvable : {}", ex.getMessage());
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(AuthentificationUnSuccessfulException.class)
    public ProblemDetail handleAuthentificationUnSuccessful(AuthentificationUnSuccessfulException exception) {
        log.warn("Échec d'authentification");
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, exception.getMessage());
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ProblemDetail handleDuplicateKeyException(DuplicateKeyException ex) {
        Throwable cause = ex.getMostSpecificCause();
        log.warn("Valeur déjà présente : {}", cause.getMessage());
        if (cause instanceof MongoWriteException writeException) {
            return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, writeException.getError().getMessage());
        }
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "A value you have entered is already present in the DB");
    }

    @ExceptionHandler(SignatureException.class)
    public ProblemDetail handleJWTSignatureException() {
        log.warn("Signature JWT invalide");
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "The jwt token was not signed by this application");
    }

    @ExceptionHandler(JwtException.class)
    public ProblemDetail handleJwtException(JwtException exception) {
        log.warn("JWT invalide : {}", exception.getMessage());
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleArgumentNotValidException(MethodArgumentNotValidException ex) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The following fields were incorrect : ");
        ex.getBindingResult().getFieldErrors().forEach(error ->
                stringBuilder.append("[%s : %s] ".formatted(error.getField(), error.getDefaultMessage())));
        log.warn("Requête invalide : {}", stringBuilder);
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, stringBuilder.toString());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail handleArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        log.warn("Paramètre invalide : {}", ex.getMessage());
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(HttpMessageConversionException.class)
    public ProblemDetail handleHttpMessageConversionErrorException(HttpMessageConversionException ex) {
        log.warn("Corps de requête illisible : {}", ex.getMessage());
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnknowException(Exception ex) {
        log.error("Exception inconnue", ex);
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "The exception is unknown, please check the logs and report to the official repository.");
    }
}