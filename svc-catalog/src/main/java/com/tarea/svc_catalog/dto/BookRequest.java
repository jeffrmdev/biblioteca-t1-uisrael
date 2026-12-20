package com.tarea.svc_catalog.dto;

import com.tarea.svc_catalog.model.Category;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BookRequest {
    @NotBlank(message = "isbn is required.")
    @Size(max = 20, message = "isbn must be no longer than 20 characters.")
    private String isbn;

    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title must be no longer than 150 characters.")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 50, message = "Author must be no longer than 50 characters.")
    private String author;

    @NotBlank(message = "Publisher is required.")
    @Size(max = 150, message = "Publisher must be no longer than 150 characters.")
    private String publisher;

    @Min(value = 1000, message = "Year is not valid.")
    private Integer publicationYear;

    @NotNull(message = "Stock is required.")
    @Min(value = 0, message = "Stock must be zero or greater.")
    private Integer totalStock;

    @NotNull(message = "Available stock is required.")
    @Min(value = 0, message = "Available stock must be zero or greater.")
    private Integer availableStock;

    @NotNull(message = "Category is required.")
    private Category category;
}
