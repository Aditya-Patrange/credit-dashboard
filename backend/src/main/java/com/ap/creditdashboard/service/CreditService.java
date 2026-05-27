package com.ap.creditdashboard.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.ap.creditdashboard.config.client.CreditApiClient;
import com.ap.creditdashboard.dto.credit.CreditBalanceResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreditService {

	private final CreditApiClient creditApiClient;
    private final TokenService tokenService;

    public CreditBalanceResponseDto fetchCreditBalance() {

        String token = tokenService.getValidToken();

        try {

            CreditBalanceResponseDto response =
                    creditApiClient.fetchBalance(token);

            tokenService.updateLastApiCallTime();

            return response;

        } catch (WebClientResponseException.Unauthorized ex) {

            String newToken = tokenService.generateAndStoreToken();

            CreditBalanceResponseDto response =
                    creditApiClient.fetchBalance(newToken);

            tokenService.updateLastApiCallTime();

            return response;
        }
    }
}
