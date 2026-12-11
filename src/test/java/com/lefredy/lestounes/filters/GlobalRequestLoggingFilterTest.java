package com.lefredy.lestounes.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class GlobalRequestLoggingFilterTest {
    @InjectMocks
    private GlobalRequestLoggingFilter globalRequestLoggingFilter;

    @Test
    public void doFilter_doesNotThrow() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain chain = new MockFilterChain();
        assertDoesNotThrow(() -> globalRequestLoggingFilter.doFilter(request, response, chain));
    }

    @Test
    void shouldLog_authRoutes_areNeverLogged() {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/v1/users/auth/public/login");

        assertFalse(globalRequestLoggingFilter.shouldLog(request));
    }
}