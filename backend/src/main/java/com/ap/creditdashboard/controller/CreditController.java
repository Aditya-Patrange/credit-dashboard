package com.ap.creditdashboard.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ap.creditdashboard.dto.credit.CreditBalanceResponseDto;
import com.ap.creditdashboard.service.CreditService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/credit")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CreditController {

	private final CreditService creditService;

    @GetMapping("/balance")
    public ResponseEntity<CreditBalanceResponseDto> fetchBalance() {

        CreditBalanceResponseDto response =
                creditService.fetchCreditBalance();

        return ResponseEntity.ok(response);
    }
}
