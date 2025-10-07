package wf.garnier.spring.security.thegoodparts;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

public class RobotAuthenticationFilter extends OncePerRequestFilter {

    private final static String HEADER_NAME = "x-robot-secret";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. Decide if we want to apply this filter
        if (!Collections.list(request.getHeaderNames()).contains(HEADER_NAME)) {
            filterChain.doFilter(request, response);
            return;
        }

        // never go any further if the header doesn't exist

        // 2. Check credentials and decide if we should [authenticate | reject]
        if(!request.getHeader(HEADER_NAME).equalsIgnoreCase("beep-boop")) {
            // reject the request
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setCharacterEncoding("UTF-8");
            response.setContentType("text/plain;charset=utf-8");
            response.getWriter().write("\uD83E\uDD16 You are not Mrs Robot");
            return;
        }
        // 3. Authenticate
        var auth = new RobotAuthenticationToken();
        SecurityContext emptyContext = SecurityContextHolder.createEmptyContext();
        emptyContext.setAuthentication(auth);
        SecurityContextHolder.setContext(emptyContext);


        // 4. Call Next Filter
        filterChain.doFilter(request, response);
    }

}
