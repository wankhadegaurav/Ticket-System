package Ticket_Support_System.com.ticketsystem.javaUtility;



import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter
{

    @Autowired
    private JwtUtlity jwtUtlity;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException
    {
            String header=request.getHeader("Authorization");
            String email=null;
            String token=null;
            String role=null;

            if(header!=null && header.startsWith("Bearer "))
            {
                    token=header.substring(7);
                    email=jwtUtlity.extractEmail(token);
                    role=jwtUtlity.extractRoles(token);
            }

            if(email!=null && SecurityContextHolder.getContext().getAuthentication()==null)
            {
                if(jwtUtlity.validateToken(token)){
                    SimpleGrantedAuthority authority=new SimpleGrantedAuthority(role);
                    UsernamePasswordAuthenticationToken auth=new UsernamePasswordAuthenticationToken(email,null, Collections.singleton(authority));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }

            }
             filterChain.doFilter(request,response);
    }
}
