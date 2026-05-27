package com.ap.creditdashboard.dto.credit;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditBalanceResponseDto {

	private Double balanceCredit;
    private Double usedCredit;
    private String type;
}
