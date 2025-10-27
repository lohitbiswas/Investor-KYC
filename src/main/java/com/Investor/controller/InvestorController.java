package com.Investor.controller;

import com.Investor.DTO.InvestorRequestDTO;
import com.Investor.DTO.InvestorResponseDTO;
import com.Investor.model.Investor;
import com.Investor.services.InvestorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/investors")
public class InvestorController {

    private final InvestorService investorService;

    public InvestorController(InvestorService investorService) {
        this.investorService = investorService;
    }

    // ✅ Create Investor
    @PostMapping
    public InvestorResponseDTO createInvestor(@Valid @RequestBody InvestorRequestDTO request) {
        Investor investor = new Investor();
        investor.setName(request.getName());
        investor.setEmail(request.getEmail());
//        return investorService.saveInvestor(investor);
        Investor savedInvestor = investorService.saveInvestor(investor);
        return new InvestorResponseDTO(savedInvestor.getId(), savedInvestor.getName(), savedInvestor.getEmail(), "Investor created successfully");
    }

    // ✅ Get All Investors
    @GetMapping
    public List<InvestorResponseDTO> getAllInvestors() {
        List<Investor> investor = investorService.getAllInvestors();
        return investor.stream().map(investor1 -> new InvestorResponseDTO(
                investor1.getId(),
                investor1.getName(),
                investor1.getEmail(),
                "Investors retrieved successfully"
        )).collect(Collectors.toList());
    }

    // ✅ Get Investor by ID
    @GetMapping("/{id}")
    public Optional<Investor> getInvestorById(@PathVariable Long id) {
        return investorService.getInvestorById(id);
    }

    // ✅ Delete Investor
    @DeleteMapping("/{id}")
    public void deleteInvestor(@PathVariable Long id) {
        investorService.deleteInvestor(id);
    }
}
