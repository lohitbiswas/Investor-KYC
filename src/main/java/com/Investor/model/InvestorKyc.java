package com.Investor.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "investor_profile")
public class InvestorKyc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tax_status;
    private String pan_number;
    private String name_on_pan;
    private String date_of_birth;
    private String mobile_number;
    private String email;
}
