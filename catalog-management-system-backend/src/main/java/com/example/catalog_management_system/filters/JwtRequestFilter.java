package com.example.catalog_management_system.filters;

import com.example.catalog_management_system.services.jwt.UserDetailsServiceImpl;
import com.example.catalog_management_system.utils.JwitUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtRequestFilter  extends OncePerRequestFilter {
    private final UserDetailsServiceImpl userDetailsService;

    private final JwitUtil jwitUtil;

    public JwtRequestFilter(UserDetailsServiceImpl userDetailsService, JwitUtil jwitUtil) {
        this.userDetailsService = userDetailsService;
        this.jwitUtil = jwitUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String requestPath = request.getServletPath();

        // Skip JWT validation for authentication and signup paths
        if ("/authentication".equals(requestPath) || "/signup".equals(requestPath)) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader=request.getHeader("Authorization");
        String token=null;
        String username=null;

        if(authHeader!=null && authHeader.startsWith("Bearer ")){
            token=authHeader.substring(7);
            username=jwitUtil.extractUserName(token);
        }
        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            UserDetails userDetails=userDetailsService.loadUserByUsername(username);

            if(jwitUtil.validateToken(token,userDetails)){
                UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            }
        }
        filterChain.doFilter(request,response);
    }
}
// JwtRequestFilter intercepts each request to validate JWT tokens, except for paths like /authentication and /signup.
// Extracts the JWT token from the Authorization header, verifies its validity, and sets the authentication context.
