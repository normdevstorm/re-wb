package com.normdevstorm.renting_platform.service;
import com.normdevstorm.renting_platform.entity.User;
import com.normdevstorm.renting_platform.repository.UserRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    @Autowired
    public UserService(
            UserRepository userRepository
    ) {
        this.userRepository = userRepository;
    }

    public User findUserById(UUID userId) {
        try {
            return userRepository.findByUserId(userId);
        } catch (Exception e) {
            throw new RuntimeException("User not found with id: " + userId);
        }
    }
}
