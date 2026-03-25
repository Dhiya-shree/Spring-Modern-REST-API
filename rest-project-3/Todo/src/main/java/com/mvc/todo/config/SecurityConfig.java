package com.mvc.todo.config;

import com.mvc.todo.entity.User;
import com.mvc.todo.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final UserRepository userRepository;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(UserRepository userRepository, JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.userRepository = userRepository;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    // Authentication manager
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
        return config.getAuthenticationManager();
    }

   @Bean
    public UserDetailsService userDetailsService() {

        return mail -> {
            System.out.println("Mail "+mail);
            User user=userRepository.findByMail(mail).orElseThrow(()->(
                    new UsernameNotFoundException("User not found")
            ));
            System.out.println(user+" "+user.getMail());
            user.getAuthorityList().stream().forEach(auth-> System.out.println(auth.getAuthority()));
            return (UserDetails) user;
        };

   }

   @Bean
   public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
   }

    @Bean
    public AuthenticationEntryPoint customEntryPoint(){
        return((request, response, authException) -> {

                response.setStatus(HttpStatus.FORBIDDEN.value());
                response.setContentType("application/json");
                response.setHeader("WWW-Authenticate"," ");
                response.getWriter().write("Unauthorized access detcted! Please login .");
        });
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http){
        http.authorizeHttpRequests(config->
                config .requestMatchers("/auth","/auth/**").permitAll()
                        .requestMatchers("/docs","/docs/**","/swagger-ui/**",
                                "/v3/api-docs/**","/swagger-resources/**","/webjars/**").permitAll()
                        .requestMatchers("/user/**","/user").permitAll()
                        .requestMatchers("/todo","/todo/**").hasRole("EMPLOYEE")
                        .requestMatchers("/admin","/admin/**").hasAuthority("ROLE_ADMIN")
                        .anyRequest().authenticated()
        );
        http.formLogin(form->form.disable());
        http.csrf(csrf->csrf.disable());
        http.exceptionHandling(ex->ex.authenticationEntryPoint(customEntryPoint()));
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }


}
