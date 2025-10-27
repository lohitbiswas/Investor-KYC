package com.Investor.services.Impl;

import com.Investor.model.Investor;
import com.Investor.repository.InvestorRepository;
import com.Investor.services.InvestorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InvestorServiceImpl implements InvestorService {
    private final InvestorRepository investorRepository;

    public InvestorServiceImpl(InvestorRepository investorRepository) {
        this.investorRepository = investorRepository;
    }

    @Override
    public Investor saveInvestor(Investor investor) {
        return investorRepository.save(investor);
    }

    public List<Investor> getAllInvestors() {
        return investorRepository.findAll();
    }

    @Override
    public Optional<Investor> getInvestorById(Long id) {
        return investorRepository.findById(id);
    }

    @Override
    public void deleteInvestor(Long id) {

    }

    @Override
    public Investor updateInvestor(Long id, Investor investor) {
        return null;
    }

}
