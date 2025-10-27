package com.Investor.services;

import com.Investor.model.Investor;

import java.util.List;
import java.util.Optional;

public interface InvestorService {
    Investor saveInvestor(Investor investor);

    List<Investor> getAllInvestors();

    Optional<Investor> getInvestorById(Long id);

    void deleteInvestor(Long id);

    Investor updateInvestor(Long id, Investor investor);

}
