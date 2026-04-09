package com.insurepro.auth.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger log =
            LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws java.io.IOException,
            jakarta.servlet.ServletException {

        String token = request.getHeader("Authorization");

        if (token == null) {
            log.debug("No JWT token found for URI={}",
                    request.getRequestURI());
        } else {
            log.debug("JWT token received for URI={}",
                    request.getRequestURI());
        }

        chain.doFilter(request, response);
    }
}
