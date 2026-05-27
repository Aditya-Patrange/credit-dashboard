package com.ap.creditdashboard.config.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.ap.creditdashboard.dto.credit.CreditBalanceResponseDto;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CreditApiClient {

	private final WebClient webClient;

    @Value("${external.credit.url}")
    private String creditUrl;

    public CreditBalanceResponseDto fetchBalance(String token) {

        return webClient
                .get()
                .uri(creditUrl)
                .header("x-access-token", token)
                .retrieve()
                .bodyToMono(CreditBalanceResponseDto.class)
                .block();
    }
}
