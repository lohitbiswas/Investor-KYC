package com.Investor.services.Impl;

import com.Investor.model.InvestorKyc;
import com.Investor.repository.ValidatePanRepository;
import com.Investor.services.ValidatePanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class ValidatePanServiceImpl implements ValidatePanService {
    private final ValidatePanRepository validatePanRepository;

    @Autowired
    private RestTemplate restTemplate;

    public ValidatePanServiceImpl(ValidatePanRepository validatePanRepository) {
        this.validatePanRepository = validatePanRepository;
    }

    @Override
    public InvestorKyc saveInvestorKyc(InvestorKyc investorKyc) {
        Map<String, Object> newPayload = new HashMap<>();
        newPayload.put("UserId", "Indusnet");
        newPayload.put("Password", "VUFUX0luZHVz");
        newPayload.put("PANNo", investorKyc.getPan_number());

        Map<String, Object> body = new HashMap<>();
        body.put("ValidatePAN", newPayload);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // ✅ Create HttpEntity (this was missing)
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        String url = "http://localhost:4000/api/v1/absl-kyc-internal/validatePAN"; // Replace with actual URL
        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);
        System.out.println(response.getBody());

        // Extract ValidatePANResult from response
        Object validatePANResult = null;
        if (response.getBody() != null) {
            validatePANResult = response.getBody().get("ValidatePANResult");
        }
        return investorKyc;
//        return validatePanRepository.save(investorKyc);
    }
}
