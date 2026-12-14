package com.lev2.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){

        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
        // query to get the user from the users table by username column
        // select {USERNAME} , {PASSWORD} , {ENABLED} from {USERS} where {USERNAME} = ?;

        var usersQuery = "select username , pw , active  from users where username = ?";
        jdbcUserDetailsManager.setUsersByUsernameQuery(usersQuery);

        // query to get the authority data
        // select {USERNAME} , {AUTHORITY} from {AUTHORITY} where {USERNAME} = ?;
        var authorityQuery = "select username , role  from authorities where username = ?";
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery(authorityQuery);

        return jdbcUserDetailsManager;
    }

//    @Bean
//    public InMemoryUserDetailsManager userDetailsManager(){
//        UserDetails john = User.builder()
//                .username("john")
//                .password("{noop}test123")
//                .roles("EMPLOYEE")
//                .build();
//
//        UserDetails mary = User.builder()
//                .username("mary")
//                .password("{noop}test123")
//                .roles("EMPLOYEE" , "MANAGER")
//                .build();
//
//        UserDetails susan = User.builder()
//                .username("susan")
//                .password("{noop}test123")
//                .roles("EMPLOYEE" , "MANAGER" , "ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(john , mary , susan);
//    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        http.authorizeHttpRequests(configuer ->
                configuer
                        .requestMatchers(HttpMethod.GET , "/api/members").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET , "/api/members/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.POST , "/api/members").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT , "/api/members").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PATCH , "/api/members").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE , "/api/members/**").hasRole("ADMIN")
                        .requestMatchers("/book/**").permitAll()
                        .requestMatchers("/error").permitAll()


        );

        http.httpBasic(Customizer.withDefaults());

        http.csrf(csrf->csrf.disable());
        return http.build();
    }
}
