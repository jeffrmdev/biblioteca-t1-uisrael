package com.tarea.svc_prestamos.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "loans")
public class Loan {
    @Id
    private String id;

    private String isbn;
    private String memberId;
    private String fechaPrestamo;
    private String fechaDevolucionEstimada;
    private String estado;
}
