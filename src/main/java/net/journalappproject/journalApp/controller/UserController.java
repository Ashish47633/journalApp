package net.journalappproject.journalApp.controller;

import net.journalappproject.journalApp.api.response.WeatherResponse;
import net.journalappproject.journalApp.entity.User;
import net.journalappproject.journalApp.service.UserService;
import net.journalappproject.journalApp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;
    


    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDb = userService.findByUserName(userName);
        userInDb.setUserName(user.getUserName());
        userInDb.setPassword(user.getPassword());
        userService.saveNewUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{userName}")
    public ResponseEntity<?> deleteUser(@PathVariable String userName){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        authentication.getName();
        User user = userService.deleteUserByUserName(userName);
        if(user != null){
            return new ResponseEntity<>("Delete Successful", HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>("User not Found with username..",HttpStatus.NOT_FOUND);
    }

    @GetMapping
    public ResponseEntity<?> getUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherService.getWeather("Bangalore");
        String weatherInfo = "";
        if(weatherResponse != null){
            weatherInfo = "Weather Feels Like: " + weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("Hello," + authentication.getName() + " " + weatherInfo, HttpStatus.OK);
    }
}
