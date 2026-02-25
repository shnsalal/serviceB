package com.example.serviceB.serviceB;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    
    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable("id") Long id){
        UserDto user = new UserDto();
        user.setId(id);
        user.setName("User " + id);
        return user;
    }
}
