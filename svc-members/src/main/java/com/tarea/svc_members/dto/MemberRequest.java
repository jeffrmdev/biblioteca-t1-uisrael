package com.tarea.svc_members.dto;

import com.tarea.svc_members.model.MemberType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MemberRequest {
    @NotBlank(message = "id is required.")
    private String id;

    @NotBlank(message = "name is required.")
    private String name;

    @NotBlank(message = "email is required.")
    @Email(message = "email is not valid.")
    private String email;

    @NotNull(message = "memberType is required.")
    private MemberType memberType;

    private String dateRegister;

    @Min(value = 0, message = "activeLoansCount must be zero or greater.")
    private Integer activeLoansCount;
}
