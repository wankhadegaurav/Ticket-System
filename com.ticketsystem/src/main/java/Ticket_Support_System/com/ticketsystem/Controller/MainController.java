package Ticket_Support_System.com.ticketsystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import Ticket_Support_System.com.ticketsystem.DTO.Login;
import Ticket_Support_System.com.ticketsystem.Repository.Userrepository;
import Ticket_Support_System.com.ticketsystem.entity.User;
import Ticket_Support_System.com.ticketsystem.javaUtility.JwtUtlity;

@RestController
public class MainController
{
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtlity jwtUtlity;

    @Autowired
    private Userrepository userrepository;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login login)
    {
           org.springframework.security.core.Authentication authenticate =authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.getEmail(),login.getPassword()));
            if(authenticate.isAuthenticated())
            {
                    User dbuser=userrepository.findByEmail(login.getEmail())
                            .orElseThrow(()->new UsernameNotFoundException("User not found"));

                    String token=jwtUtlity.generateToken(dbuser.getEmail(),dbuser.getRole());

                    return ResponseEntity.ok().body(token);
            }
            else
            {
                    return ResponseEntity.badRequest().body("User not validate");
            }
    }


}
