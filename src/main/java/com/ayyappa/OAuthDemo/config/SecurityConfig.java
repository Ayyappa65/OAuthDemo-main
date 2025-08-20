package com.ayyappa.OAuthDemo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.SecurityFilterChain;

import com.ayyappa.OAuthDemo.service.UserService;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserService userService;


    /*
     * Security filter chain
     * configures the security settings for the application
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers("/api/public").permitAll() // Public API
                        .anyRequest().authenticated()
                )

                // Configure OAuth2 login
                .oauth2Login(oauth2 -> oauth2
                        .userInfoEndpoint(userInfo -> userInfo
                                .oidcUserService(oidcUserService())));

        return http.build();
    }

    /**
     * Custom OIDC(OAuth2 open id connect) User Service
     * verifies if the user is existing or not
     */
    @Bean
    public OAuth2UserService<OidcUserRequest, OidcUser> oidcUserService() {
        return userRequest -> {
            OidcUser user = new org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService().loadUser(userRequest);
            
            if (user.getEmail() == null) {
                throw new RuntimeException("Email required");
            }
            
            String email = user.getEmail();
            if (!userService.isExistingUser(email)) {
                userService.addUser(email);
                System.out.println("New user registered: " + email);
            } else {
                System.out.println("Existing user logged in: " + email);
            }
            
            return user;
        };
    }
}
