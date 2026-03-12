package com.studyplanner.planner.service;

import com.studyplanner.planner.model.User;
import com.studyplanner.planner.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public void registerUser(User user){
        // ensure new users have a role; default to regular USER
        if(user.getRole() == null){
            user.setRole(com.studyplanner.planner.model.Role.USER);
        }
        userRepository.save(user);
    }

    public Optional<User> findByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    /**
     * Authenticate a user by email and password.
     */
    public User login(String email, String password){
        return userRepository.findByEmail(email)
                .filter(u -> u.getPassword().equals(password))
                .orElse(null);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
}