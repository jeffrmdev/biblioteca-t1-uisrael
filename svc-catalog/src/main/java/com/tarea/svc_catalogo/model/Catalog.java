package com.tarea.svc_catalogo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "catalog")
public class Catalog {
    @Id
    private String isbn;

    @Column(nullable = false)
    private String titulo;

    private String autor;
    private String genero;


    private Integer anioPublicacion;
    private Boolean disponible;
    private Integer copiasTotales;
    private Integer copiasDispoinibles;

}
