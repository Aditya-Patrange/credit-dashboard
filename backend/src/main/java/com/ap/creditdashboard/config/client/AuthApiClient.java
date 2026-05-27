package com.ap.creditdashboard.config.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.ap.creditdashboard.dto.auth.AuthRequestDto;
import com.ap.creditdashboard.dto.auth.AuthResponseDto;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthApiClient {

	 private final WebClient webClient;

	    @Value("${external.auth.url}")
	    private String authUrl;

	    @Value("${external.auth.email}")
	    private String email;

	    @Value("${external.auth.password}")
	    private String password;

	    public AuthResponseDto authenticate() {
	    	
	        AuthRequestDto requestDto =
	                new AuthRequestDto(email, password);

	        System.out.println("Auth URL: " + authUrl);
	        System.out.println("Email from properties: " + email);
	        System.out.println("Password from properties: " + password);

	        System.out.println("Email: " + requestDto.getEmailId());
	        System.out.println("Password: " + requestDto.getPassword());

	        return webClient
	                .post()
	                .uri(authUrl)
	                .header("Content-Type", "application/json")
	                .header("Accept", "application/json")
	                .header("User-Agent", "PostmanRuntime/7.32.3")
	                .bodyValue(requestDto)
	                .retrieve()
	                .bodyToMono(AuthResponseDto.class)
	                .block();
	    }
}
