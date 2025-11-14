package Ticket_Support_System.com.ticketsystem.Services;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import Ticket_Support_System.com.ticketsystem.Repository.Userrepository;
import Ticket_Support_System.com.ticketsystem.entity.User;

@Component
public class UserService implements UserDetailsService
{

    @Autowired
    private Userrepository userrepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {
       User user=userrepository.findByEmail(username)
                .orElseThrow(()->new UsernameNotFoundException("user not found"));
            return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    Collections.singleton(new SimpleGrantedAuthority(user.getRole().name()))
            );
    }
}
