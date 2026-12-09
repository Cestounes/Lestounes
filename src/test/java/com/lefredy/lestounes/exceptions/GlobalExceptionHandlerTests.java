package com.lefredy.lestounes.exceptions;

import com.sun.jdi.Method;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.security.SignatureException;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.springframework.beans.PropertyEditorRegistry;
import org.springframework.core.MethodParameter;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.beans.PropertyEditor;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTests {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleDocumentNotFound_returns404() {
        ProblemDetail problem = handler.handleDocumentNotFound(new DocumentNotFoundException());

        assertEquals(404, problem.getStatus());
    }

    @Test
    void handleAuthentificationUnSuccessful_returns401() {
        ProblemDetail problem = handler.handleAuthentificationUnSuccessful( new AuthentificationUnSuccessfulException());

        assertEquals(401, problem.getStatus());
    }
    @Test
    void handleDuplicateKeyException_return409(){
        ProblemDetail problem = handler.handleDuplicateKeyException( new DuplicateKeyException("hello world"));

        assertEquals(409, problem.getStatus());
    }
    @Test
    void  handleJWTSignatureException_return401(){
        ProblemDetail problem = handler.handleJWTSignatureException();

        assertEquals(401, problem.getStatus());
    }
    @Test
    void  handlehandleJwtException_return401(){
        ProblemDetail problem = handler.handleJwtException(new JwtException("uwu"));

        assertEquals(401, problem.getStatus());
    }
    @Test
    void  handleArgumentNotValidException_return400(){
        ProblemDetail problem = handler.handleArgumentNotValidException(new MethodArgumentNotValidException(new MethodParameter(Object.class.getMethods()[0], 0), new BindingResult() {
            @Override
            public @Nullable Object getTarget() {
                return null;
            }

            @Override
            public Map<String, Object> getModel() {
                return Map.of();
            }

            @Override
            public @Nullable Object getRawFieldValue(String field) {
                return null;
            }

            @Override
            public @Nullable PropertyEditor findEditor(@Nullable String field, @Nullable Class<?> valueType) {
                return null;
            }

            @Override
            public @Nullable PropertyEditorRegistry getPropertyEditorRegistry() {
                return null;
            }

            @Override
            public String[] resolveMessageCodes(String errorCode) {
                return new String[0];
            }

            @Override
            public String[] resolveMessageCodes(String errorCode, String field) {
                return new String[0];
            }

            @Override
            public void addError(ObjectError error) {

            }

            @Override
            public String getObjectName() {
                return "";
            }

            @Override
            public void reject(String errorCode, Object @Nullable [] errorArgs, @Nullable String defaultMessage) {

            }

            @Override
            public void rejectValue(@Nullable String field, String errorCode, Object @Nullable [] errorArgs, @Nullable String defaultMessage) {

            }

            @Override
            public List<ObjectError> getGlobalErrors() {
                return List.of();
            }

            @Override
            public List<FieldError> getFieldErrors() {
                return List.of();
            }

            @Override
            public @Nullable Object getFieldValue(String field) {
                return null;
            }
        }));

        assertEquals(400, problem.getStatus());
    }
    @Test
    void  handleArgumentTypeMismatchException_return400(){
        ProblemDetail problem = handler.handleArgumentTypeMismatchException(new MethodArgumentTypeMismatchException(null,null,"dad",new MethodParameter(Object.class.getMethods()[0], 0),null));

        assertEquals(400, problem.getStatus());
    }
    @Test
    void  handleHttpMessageConversionErrorException_return400(){
        ProblemDetail problem = handler.handleHttpMessageConversionErrorException(new HttpMessageConversionException("uwu"));

        assertEquals(400, problem.getStatus());
    }
    @Test
    void handleUnknowException_return500(){
        ProblemDetail problem = handler.handleUnknowException(new Exception());

        assertEquals(500, problem.getStatus());
    }
}