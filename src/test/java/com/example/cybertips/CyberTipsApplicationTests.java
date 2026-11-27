package com.example.cybertips;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockFilterChain;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CyberTipsApplicationTests {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private SecurityHeadersFilter securityHeadersFilter;

    @Test
    void contextLoads() {
        assertNotNull(applicationContext);
    }

    @Test
    void applicationStarts() {
        assertDoesNotThrow(() ->
            CyberTipsApplication.main(
                new String[]{"--server.port=0"}
            )
        );
    }

    @Test
    void securityHeadersAreApplied() throws Exception {

        MockHttpServletRequest request =
                new MockHttpServletRequest();

        MockHttpServletResponse response =
                new MockHttpServletResponse();

        MockFilterChain filterChain =
                new MockFilterChain();

        securityHeadersFilter.doFilter(
                request, response, filterChain
        );

        assertEquals("DENY",
                response.getHeader("X-Frame-Options"));

        assertEquals("nosniff",
                response.getHeader("X-Content-Type-Options"));

        assertNotNull(
                response.getHeader("Content-Security-Policy"));

        assertEquals(
                "no-store, no-cache, must-revalidate, max-age=0",
                response.getHeader("Cache-Control"));

        assertEquals("no-cache",
                response.getHeader("Pragma"));

        assertNotNull(response.getHeader("Expires"));

        assertEquals(
                "camera=(), microphone=(), geolocation=()",
                response.getHeader("Permissions-Policy"));

        assertEquals("require-corp",
                response.getHeader("Cross-Origin-Embedder-Policy"));

        assertEquals("same-origin",
                response.getHeader("Cross-Origin-Opener-Policy"));

        assertEquals("same-origin",
                response.getHeader("Cross-Origin-Resource-Policy"));

        assertNotNull(filterChain.getRequest());
    }
}