package com.example.catalog_management_system.services.auth;

import com.example.catalog_management_system.dto.SignupRequest;
import com.example.catalog_management_system.dto.UserDto;
import com.example.catalog_management_system.entity.User;
import com.example.catalog_management_system.enums.UserRole;
import com.example.catalog_management_system.exception.UserAlreadyExistsException;
import com.example.catalog_management_system.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl implements AuthService{
    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    @Transactional
    public UserDto createUser(SignupRequest signupRequest){
        logger.info("Creating new user with email: {}", signupRequest.getEmail());
        try{
        if (hasUserWithEmail(signupRequest.getEmail())) {
            logger.error("User with email already exists: {}", signupRequest.getEmail());
            throw new UserAlreadyExistsException("User with email " + signupRequest.getEmail() + " already exists.");
        }
        User user=new User();

        user.setEmail(signupRequest.getEmail());
        user.setName(signupRequest.getName());
        user.setPassword(new BCryptPasswordEncoder().encode(signupRequest.getPassword()));
        user.setRole(UserRole.USER);
        User createdUser=userRepository.save(user);
        logger.debug("User created successfully with ID: {}", createdUser.getId());

        UserDto userDto=new UserDto();
        userDto.setId(createdUser.getId());
        userDto.setEmail(createdUser.getEmail());
        userDto.setName(createdUser.getName());
        userDto.setUserRole(createdUser.getRole());
        return userDto;
    } catch (UserAlreadyExistsException ex) {
        // Custom handling for user already exists
        logger.error("User already exists exception: {}", ex.getMessage());
        throw ex;

    } catch (Exception ex) {
        // General exception handling
        logger.error("An error occurred while creating user: {}", ex.getMessage());
        throw new RuntimeException("Error creating user: " + signupRequest.getEmail(), ex);
    }
    }
    public  Boolean hasUserWithEmail(String email){
        logger.info("Checking if a user exists with email: {}", email);
        boolean userExists = userRepository.findFirstByEmail(email).isPresent();
        logger.debug("User with email {} exists: {}", email, userExists);
        return userExists;
    }
    @Transactional
    @PostConstruct
    public void createAdminAccount() {
        logger.info("Checking if admin account exists.");
        try {
            User adminAccount = userRepository.findByRole(UserRole.ADMIN);

            if (adminAccount == null) {
                logger.info("No admin account found. Creating default admin account.");

                User user = new User();
                user.setEmail("admin@test.com");
                user.setName("admin");
                user.setRole(UserRole.ADMIN);
                user.setPassword(new BCryptPasswordEncoder().encode("admin"));
                userRepository.save(user);
                logger.info("Admin account created successfully.");
            } else {
                logger.info("Admin account already exists.");
            }
        } catch (Exception ex) {
            logger.error("An error occurred while checking/creating admin account: {}", ex.getMessage());
            throw new RuntimeException("Error creating admin account", ex);
        }
    }
}
// AuthServiceImpl handles user authentication and registration functionalities.
// It provides methods to create new users, check for existing users by email, and ensure an admin account exists in the system.
// Passwords are securely hashed using BCrypt, and logging is implemented to track operations and potential issues.
