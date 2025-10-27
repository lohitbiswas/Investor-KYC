package com.Investor.controller;

import com.Investor.model.InvestorKyc;
import com.Investor.services.ValidatePanService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/absl/validate-pan")
public class ValidatePanController {

    private final ValidatePanService validatePanService;

    public ValidatePanController(ValidatePanService validatePanService) {
        this.validatePanService = validatePanService;
    }

    @PostMapping("/")
    public InvestorKyc validatePan(@RequestBody InvestorKyc investorKyc) {
        return validatePanService.saveInvestorKyc(investorKyc);

    }

}
