package net.journalappproject.journalApp.repository;

import net.journalappproject.journalApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUserName(String username);
    User deleteByUserName(String username);
}
