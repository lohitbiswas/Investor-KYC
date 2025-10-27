package com.Investor.repository;

import com.Investor.model.InvestorKyc;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValidatePanRepository extends JpaRepository<InvestorKyc, Long> {
}
