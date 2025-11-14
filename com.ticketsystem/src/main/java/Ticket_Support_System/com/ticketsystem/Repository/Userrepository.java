package Ticket_Support_System.com.ticketsystem.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Ticket_Support_System.com.ticketsystem.entity.User;

@Repository
public interface Userrepository extends JpaRepository<User,Integer>
{
     Optional<User> findByEmail(String email);
}
