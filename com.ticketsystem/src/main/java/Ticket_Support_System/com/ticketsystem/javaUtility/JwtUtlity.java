package Ticket_Support_System.com.ticketsystem.javaUtility;



import org.springframework.stereotype.Component;

import Ticket_Support_System.com.ticketsystem.entity.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;



@Component
public class JwtUtlity
{
    private final String secrect="mysecretkeymysecretkeymysecretkey123";
    private final Key key= Keys.hmacShaKeyFor(secrect.getBytes());

    public String generateToken(String email, Role role)
    {
        return Jwts.builder()
                .setSubject(email)
                .claim("role",role.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+100*60*60))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token)
    {
       try{
            Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;

       }catch (Exception e){
           return false;
       }
    }


    public String extractEmail(String token){
        return this.extractClaims(token).getSubject();
    }


    public String extractRoles(String token)
    {
        return (String) this.extractClaims(token).get("role");
    }

    public Claims extractClaims(String token)
    {
        return
        Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

}
