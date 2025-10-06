package com.cjc.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class UserConfiguration {

	@Bean
	public PasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean 
	public SecurityFilterChain filterChain (HttpSecurity httpSecurity) throws Exception
	{
		httpSecurity.csrf().disable()
		.authorizeHttpRequests()
		.antMatchers("/student").hasAnyAuthority("STUDENT","ADMIN")
		.antMatchers("teacher").hasAnyAuthority("TEACHER","ADMIN")
		.antMatchers("/admin").hasAuthority("ADMIN")
		.antMatchers("/welcome").permitAll()
		.antMatchers("/home").permitAll()
		.and()
		.formLogin()
		.and()
		.httpBasic();
		return httpSecurity.build();
	}
}
