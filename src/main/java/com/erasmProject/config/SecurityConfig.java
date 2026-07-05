package com.erasmProject.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.erasmProject.filter.JwtFilter;
import com.erasmProject.security.CustomUserDetailsService;
@Configuration
@EnableMethodSecurity
public class SecurityConfig {
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
    @Autowired
    private JwtFilter jwtFilter;
	 @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	 @Bean
	 public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration configuration) throws Exception {

	        return configuration.getAuthenticationManager();
	    }

	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	    	 http
	         .csrf(csrf -> csrf.disable())

	         .authenticationProvider(authenticationProvider())
	         .addFilterBefore(jwtFilter,
	        	        UsernamePasswordAuthenticationFilter.class)
         .authorizeHttpRequests(auth -> auth
	        	        .requestMatchers("/auth/**").permitAll()
	        	        .requestMatchers("/roles/add").permitAll()
	        	        .requestMatchers("/roles/all").permitAll()
	        	        .requestMatchers("/roles/details/**").permitAll()
	                .requestMatchers("/users/add").permitAll()
	        	        .requestMatchers("/users/details/**").permitAll()
	        	        .requestMatchers("/users/all").permitAll()
	        	        .requestMatchers("/certifications/**").permitAll()
	        	        .requestMatchers("/projects/**").permitAll()
	        	        .requestMatchers("/employee-skills/**").permitAll()
	        	        .requestMatchers("/allocations/**").permitAll()
	        	        .requestMatchers("/auditlogs/**").permitAll()
	        	        .requestMatchers("/employees/**").permitAll()
	        	        .requestMatchers("/resource-requests/**").permitAll()
	        	        
	        	       .anyRequest().authenticated());

//         .authorizeHttpRequests(auth -> auth
	//                 .requestMatchers("/auth/**").permitAll()
	  //               .requestMatchers("/roles/**").hasRole("ADMIN")
	    //             .requestMatchers("/projects/**").hasAnyRole("ADMIN", "DELIVERY_MANAGER")
          //       .requestMatchers("/employees/**").authenticated()
	        //         .anyRequest().authenticated());

	     return http.build();
	    }
	    @Bean
	    	public DaoAuthenticationProvider authenticationProvider() {
	    	    DaoAuthenticationProvider provider =
	    	            new DaoAuthenticationProvider(customUserDetailsService);
	    	    provider.setPasswordEncoder(passwordEncoder());
	        return provider;
	    }

}
