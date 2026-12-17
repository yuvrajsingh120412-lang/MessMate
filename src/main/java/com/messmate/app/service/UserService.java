package com.messmate.app.service;

import com.messmate.app.model.*;
import com.messmate.app.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class UserService {
    private final UserRepository users;
    public UserService(UserRepository users){this.users=users;}
    public User authenticate(String email,String password){return users.findByEmail(email).filter(u->u.getPassword().equals(password)).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));}
    public User createDemoUser(String name,String email,String password,String role){
        if(users.findByEmail(email).isPresent())return users.findByEmail(email).orElseThrow();
        User user="ADMIN".equalsIgnoreCase(role)?new Admin(name,email,password,"Mess Administration"):new Student(name,email,password,"DEMO-001");
        return users.save(user);
    }
    public Map<String,Object> login(String email,String password){User user=authenticate(email,password);return Map.of("id",user.getId(),"name",user.getName(),"email",user.getEmail(),"role",user.getRole());}
}
