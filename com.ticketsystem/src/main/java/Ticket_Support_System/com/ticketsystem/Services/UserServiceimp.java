package Ticket_Support_System.com.ticketsystem.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import Ticket_Support_System.com.ticketsystem.Repository.Userrepository;
import Ticket_Support_System.com.ticketsystem.entity.User;

@Service
public class UserServiceimp implements UserServices
{

        @Autowired
        private Userrepository userrepository;

        @Autowired
        private PasswordEncoder passwordEncoder;

    @Override
    public boolean SaveUser(User user)
    {
        Optional<User> exitUser=userrepository.findByEmail(user.getEmail());
        if(!exitUser.isPresent())
        {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userrepository.save(user);
            return true;
        }
        return false;
    }

    @Override
    public Optional<User> getUser(int User_id)
    {
        return userrepository.findById(User_id);
    }

    @Override
    public boolean updateUser(User user,int userid)
    {
        User old=userrepository.findById(userid).get();
       if(old!=null){
           old.setUser_id(userid);
           old.setPassword(user.getPassword());
           old.setEmail(user.getEmail());
           old.setName(user.getName());
           old.setRole(user.getRole());
           userrepository.save(old);
           return true;
       }
       return false;
    }

    @Override
    public boolean deleteUser(int User_id)
    {
        if(userrepository.findById(User_id).isPresent()){
            userrepository.delete(userrepository.findById(User_id).get());
            return true;
        }
        return false;
    }
}
