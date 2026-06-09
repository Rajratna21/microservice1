package com.microservice.service_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication
@EnableEurekaServer
public class ServiceRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceRegistryApplication.class, args);
	}

//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
//		http.csrf(csrf->csrf.ignoringRequestMatchers("/eureka/**"))
//				.authorizeHttpRequests(auth->auth.anyRequest().authenticated())
//				.httpBasic(Customizer.withDefaults());
//		return http.build();
//
//	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.ignoringRequestMatchers("/eureka/**"))
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/", "/eureka/**").permitAll()  // Allow access to Eureka dashboard
						.anyRequest().authenticated()  // Authenticate other requests
				)
				.httpBasic(Customizer.withDefaults());  // Basic HTTP authentication for other requests
		return http.build();
	}

	/*@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth.anyRequest().permitAll());

		return http.build();
	}*/
}
