package wf.garnier.spring.security.thegoodparts;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.authorizeHttpRequests(
						authorizeHttp -> {
							authorizeHttp.requestMatchers("/").permitAll();
							authorizeHttp.requestMatchers("/favicon.svg").permitAll();
							authorizeHttp.requestMatchers("/css/*").permitAll();
							authorizeHttp.requestMatchers("/error").permitAll();
							authorizeHttp.anyRequest().authenticated();
						}
				)
				.formLogin(l -> l.defaultSuccessUrl("/private"))
				.logout(l -> l.logoutSuccessUrl("/"))
				.oauth2Login(withDefaults())
                .httpBasic(withDefaults())
                .addFilterBefore(new ForbiddenFilter(), AuthorizationFilter.class)
                .addFilterBefore(new RobotAuthenticationFilter(), AuthorizationFilter.class)
                // It's just a list not a chain and order matters but yours come first
                .authenticationProvider(new DanielAuthenticationProvider())
				.build();
	}

	@Bean
	UserDetailsService userDetailsService(){
		return new InMemoryUserDetailsManager(
				User.withUsername("user")
						.password("{noop}password")
						.roles("user")
						.build()
		);
	}

    @Bean
    ApplicationListener<AuthenticationSuccessEvent> listener() {
        return event -> {
            Authentication authentication = event.getAuthentication();
            System.out.println(
                    "[%s] logged in as [%s]".formatted(authentication.getName(), authentication.getClass().getSimpleName())
            );
        };
    }

}
