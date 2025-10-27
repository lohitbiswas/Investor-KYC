package com.Investor.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class InvestorResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String message;
}
