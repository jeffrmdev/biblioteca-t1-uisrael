package com.tarea.svc_loans.service;

import com.tarea.svc_loans.dto.LoanRequest;
import com.tarea.svc_loans.model.Loan;
import com.tarea.svc_loans.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class LoanService {
    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private StringRedisTemplate redis;

    @Autowired
    private ObjectMapper objectMapper;

    public Map<String, Object> saveLoan(LoanRequest dto) {
        Loan loan = new Loan();

        //Asignar variables
        loan.setId(dto.getId());
        loan.setIsbn(dto.getIsbn());
        loan.setMemberId(dto.getMemberId());
        loan.setDateLoan(dto.getDateLoan());
        loan.setEstimatedReturnDate(dto.getEstimatedReturnDate());
        loan.setStatus(dto.getStatus());

        Loan loanSaved = loanRepository.save(loan);

        redis.delete("loan:" + loanSaved.getId());
        return Map.of(
                "message", "Loan saved successfully.",
                "id", loanSaved.getId());
    }

    public Map<String, Object> getLoan(String id) {
        String cacheKey = "loan:" + id;
        String cached = redis.opsForValue().get(cacheKey);

        if (cached != null) {
            try {
                Loan data = objectMapper.readValue(cached, Loan.class);
                return Map.of(
                        "source", "redis",
                        "data", data
                );
            } catch (Exception e) {
                redis.delete(cacheKey);
            }
        }

        Optional<Loan> response = loanRepository.findById(id);

        if (response.isEmpty()) {
            return Map.of(
                    "error", "loan not found",
                    "id", id
            );
        }

        Loan data = response.get();

        try {
            redis.opsForValue().set(cacheKey, objectMapper.writeValueAsString(data), 60, TimeUnit.SECONDS);
        } catch (Exception e) {}

        return Map.of(
                "source", "database",
                "data", data
        );
    }

    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
    }
}
