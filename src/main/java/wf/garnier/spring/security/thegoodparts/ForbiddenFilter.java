package wf.garnier.spring.security.thegoodparts;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class ForbiddenFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // STEP 1: System.out.println("⛔⛔⛔ FORBIDDEN");
        // without doFilter() what happens?

        // STEP 2:
        String forbiddenHeader = request.getHeader("x-forbidden");
        if(forbiddenHeader != null && forbiddenHeader.equalsIgnoreCase("true")) {
            // reject the request
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setCharacterEncoding("UTF-8");
            response.setContentType("text/plain;charset=utf-8");
            response.getWriter().write("⛔⛔⛔ FORBIDDEN");
            return;
        }

        filterChain.doFilter(request, response);
    }
}
