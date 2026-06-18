package com.student.management.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.student.management.filter.JwtFilter;
import com.student.management.service.CustomUserDetailServiceImpl;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
public class Security_Config {

	@Autowired
	private CustomUserDetailServiceImpl customUserDetailServiceImpl;
	
    private final JwtFilter jwtFilter;
	
	 public Security_Config(JwtFilter jwtFilter) {
	        this.jwtFilter = jwtFilter;
	    }
	
	 @Bean
	 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		 http
		 .authenticationProvider(authenticationProvider())
		    .cors(cors -> cors.configurationSource(corsConfigurationSource()))
		    .csrf(csrf -> csrf.disable())
		    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		    .authorizeHttpRequests(request -> request
		        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
		        .requestMatchers("/public/**", "/login", "/register").permitAll()
		        .requestMatchers("/Student_Profile/**").hasAnyRole("Teacher","STUDENT")
		        .requestMatchers("/admin/**").hasRole("ADMIN")
		        .requestMatchers("/admin/fee/**").hasRole("ADMIN")
		        .requestMatchers("/Student/**", "/Teacher/**").hasAnyRole("Teacher","ADMIN")
		        .anyRequest().authenticated()
		    )
		    .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();

	 }

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception{
		return config.getAuthenticationManager();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration config = new CorsConfiguration();

	    config.setAllowedOrigins(Arrays.asList(
	    		"http://localhost:5173",
	            "http://localhost:3000",
	            "https://upfixwmxmrpl6.ok.kimi.link"
	    ));
	    config.setAllowedMethods(Arrays.asList(
	    		"GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
	    ));
	    config.setAllowedHeaders(Arrays.asList("*"));
	    config.setExposedHeaders(Arrays.asList("Authorization"));
	    config.setMaxAge(3600L);
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);
	    return source;
	}
	
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
	    DaoAuthenticationProvider provider = new DaoAuthenticationProvider((UserDetailsService) customUserDetailServiceImpl);  // your CustomUserDetailServiceImpl
	    provider.setPasswordEncoder(passwordEncoder());      // BCrypt encoder
	    return provider;
	}
	
}
