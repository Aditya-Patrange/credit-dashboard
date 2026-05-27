package com.ap.creditdashboard.dto.auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthResponseDto {

	private String token;
    private String type;
}
