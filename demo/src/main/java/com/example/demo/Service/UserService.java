package com.example.demo.Service;


import com.example.demo.Repository.UserRepository;
import com.example.demo.models.Todo;
import com.example.demo.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public void createUser(User user){
         userRepository.save(user);
    }

    public User getUserById( Long userId){
        return userRepository.findById(userId).orElseThrow(()->new RuntimeException("User Not Found"));
    }
}
