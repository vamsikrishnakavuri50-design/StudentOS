package com.studentos.auth.jwt;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.authentication.
UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.
SecurityContextHolder;
import org.springframework.security.web.authentication.
WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.
OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException,
            IOException {

        String authHeader =
                request.getHeader(
                        "Authorization");

        if (authHeader == null ||
                !authHeader.startsWith(
                        "Bearer ")) {

            filterChain.doFilter(
                    request,
                    response);
            return;
        }

        try {

            String token =
                    authHeader.substring(7);

            String email =
                    jwtService
                            .extractEmail(
                                    token);

            System.out.println(
                    "JWT Email = "
                            + email);

            if (email != null &&
                    SecurityContextHolder
                            .getContext()
                            .getAuthentication()
                            == null) {

                UsernamePasswordAuthenticationToken
                        authentication =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                Collections.emptyList());

                authentication.setDetails(
                        new WebAuthenticationDetailsSource()
                                .buildDetails(
                                        request));

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(
                                authentication);

                System.out.println(
                        "Authentication Success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        filterChain.doFilter(
                request,
                response);
    }
}