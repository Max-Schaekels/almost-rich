package be.maximilien.almostrich.security.user;

import be.maximilien.almostrich.user.entity.User;
import be.maximilien.almostrich.user.entity.UserStatus;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class AlmostRichUserDetails implements UserDetails {

    private final User user;
    private final Collection<? extends GrantedAuthority> authorities;

    public AlmostRichUserDetails(User user,Collection<? extends GrantedAuthority> authorities)
    {
        this.user = user;
        this.authorities = authorities;
    }

    public Long getId()
    {
        return user.getId();
    }

    public User getUser() {
        return user;
    }

    @Override
    public String getUsername()
    {
        return user.getEmail();
    }

    @Override
    public String getPassword()
    {
        return user.getPasswordHash();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities()
    {
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired()
    {
        return true;
    }

    @Override
    public boolean isAccountNonLocked()
    {
        return user.getStatus() != UserStatus.LOCKED;
    }

    @Override
    public boolean isCredentialsNonExpired()
    {
        return true;
    }

    @Override
    public boolean isEnabled()
    {
        return user.getStatus() == UserStatus.ACTIVE;
    }
}
