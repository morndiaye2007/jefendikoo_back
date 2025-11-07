package com.exemple.jefendikoo.models;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDTO {
    @NotBlank
    private String telephone;

    @NotBlank
    private String motdepasse;
}


