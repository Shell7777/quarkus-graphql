package org.acme.dto;

import jakarta.validation.constraints.NotBlank;

public record WordDTO(
    @NotBlank(message="El texto no peude estar vacio")
    String text 
) {}
