package com.mvc.employees.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService(DataSource dataSource){
        JdbcUserDetailsManager jdbc=new JdbcUserDetailsManager(dataSource);

        jdbc.setUsersByUsernameQuery(
                "select user_id,password,active from users where user_id=?"
        );
        jdbc.setAuthoritiesByUsernameQuery(
                "select user_id,role from roles where user_id=?"
        );

        return jdbc;

    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http){
        http.authorizeHttpRequests(
                config->  config
                        .requestMatchers("/h2-console","/h2-console/**").permitAll()
                        .requestMatchers("/docs/**","/swagger-ui/**",
                                "/swagger/ui.html","/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.PUT,"/employees/").hasAnyRole("MANAGER","ADMIN")
                        .requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                        .requestMatchers("/employees","/employees/**").permitAll()
                        .anyRequest().authenticated()
        );
       http.httpBasic(basic->basic.disable());
        http.csrf(csrf->csrf.disable());
        http.exceptionHandling(exceptionHandling->{
            exceptionHandling.authenticationEntryPoint(customEntryPoint());
        });
        http.headers(headers->headers.frameOptions(frameOptionsConfig -> frameOptionsConfig.disable()));
        return http.build();
    }

    @Bean
    protected AuthenticationEntryPoint customEntryPoint() {
        return((request, response, authException) -> {
            System.out.println(request.toString()+" "+
            response.toString()+" "+authException.toString());

            // send 401 status
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");
            response.setHeader("WWW-Authenticate","/employees");
            response.getWriter().write("{\"error\":\"Unauthorized access\"}");
        });
    }

}
