package Ticket_Support_System.com.ticketsystem.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Ticket_Support_System.com.ticketsystem.Services.UserServiceimp;
import Ticket_Support_System.com.ticketsystem.entity.User;

@RestController
@RequestMapping("/user")
public class UserController
{

    @Autowired
    private UserServiceimp userServiceimp;

    @PostMapping("/register")
    public ResponseEntity<?> saveUser(@RequestBody User user)
    {
         if(userServiceimp.SaveUser(user)){
             return ResponseEntity.status(HttpStatus.CREATED).body("User Created");
         }
         else{
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User Not Created");
         }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody User user,@RequestParam("userid")int userid)
    {
           if(userServiceimp.updateUser(user,userid))
           {
               return ResponseEntity.ok("User updated");
           }
           else
           {
               return ResponseEntity.badRequest().body("User not updated");
           }
    }


    @GetMapping("/get")
    public ResponseEntity<?> getUserId(@RequestParam("userid") int userid)
    {
         Optional<User> user=userServiceimp.getUser(userid);
         return ResponseEntity.ok().body(user.get());
    }


    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser(@RequestParam("userid")int userid)
    {
        if(userServiceimp.deleteUser(userid))
        {
            return ResponseEntity.ok().body("User deleted");
        }
        else
        {
            return ResponseEntity.badRequest().body("User not Deleted");
        }
    }
}


