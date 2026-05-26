package com.example.parcial2pnc.domain.dto.request.article;

import com.example.parcial2pnc.domain.enums.MagicType;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.UUID;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CreateArticleRequest {

    @NotBlank(message = "Article name cannot be empty.")
    private String name;

    @NotNull(message = "Article type is required.")
    private MagicType type;

    @NotNull(message = "Price is required.")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0.")
    private BigDecimal price;

    @NotNull(message = "Provider ID is required.")
    private UUID providerId;
}
