package com.ai.dics.medassistan.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(@NotBlank(message = "El promt no puede estar vacio") String prompt,
                          String model )
{
}
