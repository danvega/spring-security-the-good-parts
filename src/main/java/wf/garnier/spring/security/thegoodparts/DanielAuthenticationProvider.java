package wf.garnier.spring.security.thegoodparts;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

public class DanielAuthenticationProvider implements AuthenticationProvider {
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        if (authentication.getName().equals("daniel")) {
            // ok
            UserDetails daniel = User.withUsername("daniel")
                    .password("~~~ignored~~~")
                    .roles("user", "admin")
                    .build();

            return new UsernamePasswordAuthenticationToken(daniel, null, daniel.getAuthorities());
        }
        // idk

        return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
