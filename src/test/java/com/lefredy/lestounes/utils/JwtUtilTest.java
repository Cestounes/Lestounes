package com.lefredy.lestounes.utils;

import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class JwtUtilTest {

    private final JwtUtil jwtUtil = new JwtUtil();

    @Test
    void generateToken_thenExtractUsername_returnsTheSameUsername() {
        String token = jwtUtil.generateToken("Glad");

        assertNotNull(token);
        assertEquals("Glad", jwtUtil.extractUsername(token));
    }

    @Test
    void extractUsername_throwsOnAnInvalidToken() {
        assertThrows(JwtException.class, () -> jwtUtil.extractUsername("not.a.token"));
    }
}