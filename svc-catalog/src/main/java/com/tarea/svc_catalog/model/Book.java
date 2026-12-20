package com.tarea.svc_catalog.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "catalog")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    @Size(max = 150)
    private String author;

    @Column(nullable = false)
    @Size(max = 150)
    private String publisher;

    @Column(name = "publication_year")
    private Integer publicationYear;

    @Column(name = "available_stock")
    private Integer availableStock;

    @Column(name = "total_stock")
    private Integer totalStock;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Category category;

}
