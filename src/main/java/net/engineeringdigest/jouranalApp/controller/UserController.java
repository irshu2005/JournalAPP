package net.engineeringdigest.jouranalApp.controller;

import net.engineeringdigest.jouranalApp.entity.User;
import net.engineeringdigest.jouranalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public List<org.apache.catalina.User> getAllUsers(){
        return userService.getAll();
    }

    @PostMapping
    public void createUser(@RequestBody User user){
        UserService.saveEntry(user);
    }


}
