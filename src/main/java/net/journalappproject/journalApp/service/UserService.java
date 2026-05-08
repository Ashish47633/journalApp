package net.journalappproject.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import net.journalappproject.journalApp.entity.User;
import net.journalappproject.journalApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


@Component
@Slf4j
public class UserService {

    @Autowired
    UserRepository userRepository;

    private static  final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean saveNewUser(User user){
        try{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            userRepository.save(user);
            return true;
        } catch (Exception e) {
            log.error("Exception occurred while saving user: ", e);
            log.info("Exception occurred while saving user: ", e);
            log.warn("Exception occurred while saving user: ", e);
            return false;
        }
    }


    public void saveUser(User user){
        userRepository.save(user);
    }

    public void saveAdminUsers(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER", "ADMIN"));
        userRepository.save(user);
    }

    public Optional<User> userFindById(Long id){
        return userRepository.findById(id);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public void deleteUserById(Long id){
       userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
        return userRepository.findByUserName(userName);
    }

    public User deleteUserByUserName(String userName){
        User user = userRepository.findByUserName(userName);
        if(user != null){
            userRepository.delete(user);
            return user;
        }
        return null;
    }
}
