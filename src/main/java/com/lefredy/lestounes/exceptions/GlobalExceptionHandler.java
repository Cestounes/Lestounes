package com.lefredy.lestounes.exceptions;

import com.mongodb.MongoWriteException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.jsonwebtoken.security.SignatureException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
//TODO : add logging for all exceptions with stack trace information.
    @ExceptionHandler(DocumentNotFoundException.class)
    public ProblemDetail handleDocumentNotFound(DocumentNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(AuthentificationUnSuccessfulException.class)
    public ProblemDetail handleAuthentificationUnSuccessful(AuthentificationUnSuccessfulException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, exception.getMessage());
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
    @ExceptionHandler(JwtException.class)
    public ProblemDetail handleJwtException(JwtException exception){
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, exception.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleArgumentNotValidException(MethodArgumentNotValidException ex) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The following fields were incorrect : ");
        ex.getBindingResult().getFieldErrors().forEach(error ->
                stringBuilder.append("[%s : %s] ".formatted(error.getField(), error.getDefaultMessage())));
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, stringBuilder.toString());
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ProblemDetail handleArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
    @ExceptionHandler(HttpMessageConversionException.class)
    public ProblemDetail handleHttpMessageConversionErrorException(HttpMessageConversionException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public ProblemDetail UnknowException(Exception ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "The exception is unknown, please check the logs and report to the official repository.");
        // TODO: add logging here
    }

}