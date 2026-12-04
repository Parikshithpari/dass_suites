package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig
{
	
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception 
	{
		http
		.cors(Customizer.withDefaults())
	    .csrf(csrf -> csrf.disable())
	    .authorizeHttpRequests(auth -> auth
	        .requestMatchers("/booking").permitAll()
	        .requestMatchers("/ping").permitAll()
	        .requestMatchers("/admin.html", "/dashboard.html").hasRole("ADMIN")
	        .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
	        .requestMatchers("/admin/**").hasRole("ADMIN")
	        .anyRequest().authenticated())
	    .httpBasic(Customizer.withDefaults());
		
		return http.build();
    }
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public UserDetailsService userDetailsService(BCryptPasswordEncoder encoder) 
	{
	    UserDetails admin = User.builder()
	        .username("admin")
	        .password(encoder.encode("Dasssuites@2025"))
	        .roles("ADMIN")
	        .build();

	    return new InMemoryUserDetailsManager(admin);
	}
}
