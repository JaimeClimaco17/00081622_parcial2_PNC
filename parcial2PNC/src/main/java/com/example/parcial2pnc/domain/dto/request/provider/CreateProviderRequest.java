package com.example.parcial2pnc.domain.dto.request.provider;

import com.example.parcial2pnc.domain.enums.MagicType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CreateProviderRequest {

    @NotBlank(message = "Provider name cannot be empty.")
    private String name;

    @NotNull(message = "Provider type is required.")
    private MagicType type;
}
