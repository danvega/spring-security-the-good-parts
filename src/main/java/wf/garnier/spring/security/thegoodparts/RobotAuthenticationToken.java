package wf.garnier.spring.security.thegoodparts;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;

import java.util.Collection;

public class RobotAuthenticationToken extends AbstractAuthenticationToken {

    public RobotAuthenticationToken() {
        super(AuthorityUtils.createAuthorityList("ROLE_ROBOT"));
        //setAuthenticated(true);
    }

    @Override
    public Object getCredentials() {
        return null;
    }

    @Override
    public Object getPrincipal() {
        return "Mrs Robot \uD83E\uDD16";
    }


    @Override
    public boolean isAuthenticated() {
        return true;
    }

    @Override
    public void setAuthenticated(boolean authenticated) {
        throw new RuntimeException("This is immutable, be gone!");
    }

}
