package com.tarea.svc_loans.dto;

import com.tarea.svc_loans.model.LoanStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoanRequest {
    @NotBlank(message = "id is required.")
    private String id;

    @NotBlank(message = "isbn is required.")
    private String isbn;

    @NotBlank(message = "memberId is required.")
    private String memberId;

    private String dateLoan;
    private String estimatedReturnDate;

    @NotNull(message = "status is required.")
    private LoanStatus status;
}
