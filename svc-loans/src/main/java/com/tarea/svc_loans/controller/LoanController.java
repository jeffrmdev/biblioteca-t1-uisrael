package com.tarea.svc_loans.controller;

import com.tarea.svc_loans.dto.LoanRequest;
import com.tarea.svc_loans.model.Loan;
import com.tarea.svc_loans.service.LoanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/")
    public Map<String, Object> saveLoan(@Valid @RequestBody LoanRequest dto) {
        return loanService.saveLoan(dto);
    }

    @GetMapping("/")
    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getLoan(@PathVariable String id) {
        return loanService.getLoan(id);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "running",
                "service", "svc-loans");
    }
}
