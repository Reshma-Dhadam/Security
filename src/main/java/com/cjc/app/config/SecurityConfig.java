package com.cjc.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public InMemoryUserDetailsManager UserDetailsManager()
	{
		
		UserDetails user1= User.withUsername("Reshma").password(encoder().encode("Reshma123")).authorities("STUDENT").build();
		UserDetails user2= User.withUsername("Saurabh").password(encoder().encode("Saurabh123")).authorities("EMPLOYEE").build();
		UserDetails user3= User.withUsername("Shubhda").password(encoder().encode("Shubhda123")).authorities("ADMIN").build();
		return new InMemoryUserDetailsManager(user1,user2,user3);
	}
	
	@Bean
	public PasswordEncoder encoder()
	{
		return NoOpPasswordEncoder.getInstance();
	}
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
	{
		http.authorizeHttpRequests()
		.antMatchers("/students").hasAnyAuthority("STUDENT","ADMIN")
		.antMatchers("/employees").hasAnyAuthority("EMPLOYEE","ADMIN")
		.antMatchers("/admins").hasAuthority("ADMIN")
		.antMatchers("/homes").permitAll()
		.antMatchers("/contacts").permitAll()
		.and()
		.formLogin()
		.and()
		.httpBasic();
		
		return http.build();
	}
}
