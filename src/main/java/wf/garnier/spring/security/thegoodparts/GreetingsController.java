package wf.garnier.spring.security.thegoodparts;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class GreetingsController {
	@GetMapping("/")
	public String publicPage() {
		return "public";
	}

	@GetMapping("/private")
    @PreAuthorize("hasRole('admin')")
	public String privatePage(Model model, Authentication authentication) {

        // you can get it from the security context holder
        // if controller -> service a -> service b -> service c -> service d (without passing auth all the way down)
        // thread safe
        var auth = SecurityContextHolder.getContext().getAuthentication();

        model.addAttribute("name", getName(authentication));
		return "private";
	}

	private static String getName(Authentication authentication) {
		if (authentication.getPrincipal() instanceof OidcUser oidcUser) {
			return oidcUser.getEmail();
		}
		return authentication.getName();
	}

}
