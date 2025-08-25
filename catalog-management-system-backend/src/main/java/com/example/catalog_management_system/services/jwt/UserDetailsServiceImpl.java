package com.example.catalog_management_system.services.jwt;
import com.example.catalog_management_system.entity.User;
import com.example.catalog_management_system.exception.UserNotFoundException;
import com.example.catalog_management_system.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
@Autowired
private UserRepository userRepository;
    private static final Logger logger = LoggerFactory.getLogger(UserDetailsServiceImpl.class);


    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        logger.info("Attempting to load user by username: {}", username);

        Optional<User> optionalUser= userRepository.findFirstByEmail(username);
        if(optionalUser.isEmpty()) {
            logger.error("Username {} not found", username);
            throw new UserNotFoundException("Username " +  username + "not found");
        }
        logger.info("User {} found, proceeding with authentication", username);

        return new org.springframework.security.core.userdetails.User(optionalUser.get().getEmail(),optionalUser.get().getPassword(), new ArrayList<>());
    }
}
// It provides user authentication by loading user details based on the username (email).
// If the user is found, it returns an instance of UserDetails; otherwise, it throws a UserNotFoundException.
