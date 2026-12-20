package com.tarea.svc_loans.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "loans")
public class Loan {
    @Id
    @Column(name = "id", length = 50)
    private String id;

    @Column(name = "isbn", nullable = false, length = 20)
    private String isbn;

    @Column(name = "member_id", nullable = false, length = 50)
    private String memberId;

    @Column(name = "date_loan", length = 20)
    private String dateLoan;

    @Column(name = "estimated_return_date", length = 20)
    private String estimatedReturnDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private LoanStatus status;
}
