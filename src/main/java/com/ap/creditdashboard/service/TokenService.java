package com.ap.creditdashboard.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ap.creditdashboard.config.client.AuthApiClient;
import com.ap.creditdashboard.dto.auth.AuthResponseDto;
import com.ap.creditdashboard.entity.ExternalApiToken;
import com.ap.creditdashboard.repository.ExternalApiTokenRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenService {

	   private final ExternalApiTokenRepository tokenRepository;
	    private final AuthApiClient authApiClient;

	    public String getValidToken() {

	        Optional<ExternalApiToken> optionalToken = tokenRepository.findById(1L);

	        if (optionalToken.isPresent()) {
	            return optionalToken.get().getAccessToken();
	        }

	        return generateAndStoreToken();
	    }

	    public String generateAndStoreToken() {

	        AuthResponseDto authResponse = authApiClient.authenticate();

	        ExternalApiToken tokenEntity = tokenRepository.findById(1L)
	                .orElse(new ExternalApiToken());

	        tokenEntity.setId(1L);
	        tokenEntity.setAccessToken(authResponse.getToken());
	        tokenEntity.setTokenCreatedAt(LocalDateTime.now());

	        tokenRepository.save(tokenEntity);

	        return authResponse.getToken();
	    }

	    public void updateLastApiCallTime() {

	        tokenRepository.findById(1L).ifPresent(token -> {
	            token.setLastApiCallAt(LocalDateTime.now());
	            tokenRepository.save(token);
	        });
	    }
}
