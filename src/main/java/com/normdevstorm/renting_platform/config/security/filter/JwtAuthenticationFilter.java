package com.normdevstorm.renting_platform.config.security.filter;

import com.normdevstorm.renting_platform.common.exception.custom.CustomJwtException;
import com.normdevstorm.renting_platform.common.exception.handler.GlobalExceptionHandler;
import com.normdevstorm.renting_platform.entity.User;
import com.normdevstorm.renting_platform.repository.UserRepository;
import com.normdevstorm.renting_platform.service.JwtService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.annotation.Nullable;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.function.Failable;
import org.apache.logging.log4j.ThreadContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Log4j2
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final HandlerExceptionResolver handlerExceptionResolver;
    private final GlobalExceptionHandler globalExceptionHandler;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository,
            HandlerExceptionResolver handlerExceptionResolver,
            GlobalExceptionHandler globalExceptionHandler
    ) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.handlerExceptionResolver = handlerExceptionResolver;
        this.globalExceptionHandler = globalExceptionHandler;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        // TODO: ADD PATTERN MATCHER HERE FOR SHOULD-NOT-FILTER ENDPOINTS
        String path = request.getServletPath();
        return path.matches("(/auth/signup|/auth/refresh-token|/swagger-ui/.*|/v1/api-docs|/v1/api-docs/.*)");


    }

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain) throws ServletException, IOException {
        final String authHeader = extractToken(request, response, filterChain);
        try {
            if (authHeader == null) throw new CustomJwtException("Missing JWT Token");
            final String jwt = authHeader.substring(7);

            final String username = jwtService.extractUsername(jwt, false);
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if (username != null && authentication == null) {
                User user = userRepository.findByUsername(username).orElseThrow();

                if (jwtService.isTokenValid(jwt, false)) {
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            user.getAuthorities()
                    );

                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }

                ThreadContext.put("userId", "[ userId: " + user.getUserId() + " ]");
                log.info("User authenticated");
                ThreadContext.clearMap();
            }

            filterChain.doFilter(request, response);
        } catch
        (MalformedJwtException exception) {
            logger.error(exception.getMessage());
            globalExceptionHandler.malformedJwtExceptionHandler(exception);
        }
        catch (Exception exception) {
            handlerExceptionResolver.resolveException(request, response, null, exception);
        }
    }

    @Nullable
    private static String extractToken(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        final String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return null;
        }
        return authHeader;
    }
}
