package com.major.ecommerce.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.major.ecommerce.Service.MyUserDetailService;

@Configuration
public class SecurityConfig {

    @Autowired
    private MyUserDetailService userDetailService;

    //  DATABASE LOGIN
    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider dao = new DaoAuthenticationProvider();
        dao.setUserDetailsService(userDetailService);
        dao.setPasswordEncoder(passwordEncoder());

        return dao;
    }

    //  SECURITY CONFIG (FORM + GOOGLE)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> {
                auth.requestMatchers("/**").permitAll();
                auth.requestMatchers("/admin/**").hasRole("ADMIN"); // sirf admin ke liye
auth.requestMatchers("/user/**").hasRole("USER");  // sirf user ke liye
auth.requestMatchers("/", "/login", "/oauth2/**").permitAll(); // public pages
auth.anyRequest().authenticated(); // baki pages ke liye login required

            })

            .csrf(AbstractHttpConfigurer::disable)

            //  FORM LOGIN (your existing)
            .formLogin(form -> {
                form.loginPage("/login");
                form.loginProcessingUrl("/user/do-login");
                form.successHandler(new CustomSuccessHandler());
                form.usernameParameter("email");
                form.passwordParameter("password");
            })

            //  GOOGLE LOGIN (NEW)
            .oauth2Login(oauth -> {
                oauth.loginPage("/login"); // same login page
                oauth.defaultSuccessUrl("/user/shop", true);
            })

            //  LOGOUT
            .logout(logout -> {
                logout.logoutUrl("/logout");
                logout.logoutSuccessUrl("/login?logout");
            });

        return http.build();
    }

    //  PASSWORD ENCODER
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}