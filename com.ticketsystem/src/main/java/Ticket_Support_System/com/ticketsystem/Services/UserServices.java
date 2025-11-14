package Ticket_Support_System.com.ticketsystem.Services;

import java.util.Optional;

import Ticket_Support_System.com.ticketsystem.entity.User;

public interface UserServices
{
    boolean SaveUser(User user);
    Optional<User> getUser(int User_id);
    boolean updateUser(User user,int userid);
    boolean deleteUser(int User_id);
}
