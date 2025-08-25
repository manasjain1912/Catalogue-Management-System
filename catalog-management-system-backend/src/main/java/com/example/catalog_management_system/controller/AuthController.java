package com.example.catalog_management_system.controller;

import com.example.catalog_management_system.dto.AuthenticationRequest;
import com.example.catalog_management_system.dto.SignupRequest;
import com.example.catalog_management_system.dto.UserDto;
import com.example.catalog_management_system.entity.User;
import com.example.catalog_management_system.repository.UserRepository;
import com.example.catalog_management_system.services.auth.AuthService;
import com.example.catalog_management_system.utils.JwitUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import netscape.javascript.JSObject;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Optional;

@RestController
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final JwitUtil jwitUtil;
    public static final String TOKEN_PREFIX="Bearer ";
    public static final String HEADER_STRING="Authorization";
    private final AuthService authService;
    public AuthController(AuthenticationManager authenticationManager, UserDetailsService userDetailsService, UserRepository userRepository, JwitUtil jwitUtil, AuthService authService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
        this.jwitUtil = jwitUtil;
        this.authService = authService;
    }
    @PostMapping("/authentication")
    public void createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest,
                                          HttpServletResponse response) throws IOException, JSONException {
        logger.info("Attempting to authenticate user: {}", authenticationRequest.getUsername());

        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(),
                    authenticationRequest.getPassword()));
        }catch (BadCredentialsException e){
            logger.error("Authentication failed for user: {} - Incorrect username or password", authenticationRequest.getUsername());

            throw new BadCredentialsException("Incorrect username or password");
        }
        final UserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
        Optional<User>optionalUser=userRepository.findFirstByEmail(userDetails.getUsername());
        final String jwt= jwitUtil.generateToken(userDetails.getUsername());
        if(optionalUser.isPresent()) {
            response.getWriter().write(new JSONObject()
                    .put("userId", optionalUser.get().getId())
                    .put("role", optionalUser.get().getRole())
                   // .put("token", TOKEN_PREFIX + jwt)
                    .toString()
            );
            response.addHeader("Access-Control-Expose-Headers","Authorization");
            response.addHeader("Access-Control-Allow-Headers","Authorization, X-PINGOTHER, Origin, " +
                    "X-Requested-With, Content-Type,Accept,X-Custom-header");
            response.addHeader(HEADER_STRING,TOKEN_PREFIX+jwt);
            logger.info("JWT token generated for user: {}", authenticationRequest.getUsername());

        }
    }
    @PostMapping("/signup")
    public ResponseEntity<?> signupUser(@RequestBody SignupRequest signupRequest){
        logger.info("Sign up attempt for email: {}", signupRequest.getEmail());

        if(authService.hasUserWithEmail(signupRequest.getEmail())){
            logger.warn("User with email {} already exists", signupRequest.getEmail());

            return new ResponseEntity<>("User already exists", HttpStatus.NOT_ACCEPTABLE);
        }
        UserDto userDto=authService.createUser(signupRequest);
        logger.info("User {} created successfully with ID: {}", signupRequest.getEmail(), userDto.getId());

        return new ResponseEntity<>(userDto,HttpStatus.OK);
    }
}
// Authentication controller for handling user login and signup, managing JWT generation, and logging authentication attempts.
