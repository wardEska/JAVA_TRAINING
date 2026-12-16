package com.lev2.config;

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
                        .requestMatchers(HttpMethod.GET , "/api/v1/members").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET , "/api/v1/members/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.POST , "/api/v1/members").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT , "/api/v1/members").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PATCH , "/api/v1/members").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE , "/api/v1/members/**").hasRole("ADMIN")
                        .requestMatchers("/book/**").permitAll()
                        .requestMatchers("/member/**").permitAll()
                        .requestMatchers("/loan/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers("/access-denied").permitAll()
                        // Nothing is open or closed by omission: any path without a rule
                        // above requires authentication, instead of silently 401-ing
                        // because no matcher happened to match it.
                        .anyRequest().authenticated()


        );

        // 403 (authenticated, but missing the required role) renders a styled page
        // instead of Tomcat's default error body. A 401 (not authenticated yet)
        // still gets the normal httpBasic challenge.
        http.exceptionHandling(exceptions ->
                exceptions.accessDeniedPage("/access-denied"));

        http.httpBasic(Customizer.withDefaults());

        http.csrf(csrf->csrf.disable());
        return http.build();
    }
}
