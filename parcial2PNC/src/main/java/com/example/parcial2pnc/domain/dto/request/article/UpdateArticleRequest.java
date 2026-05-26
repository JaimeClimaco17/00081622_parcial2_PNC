package com.example.parcial2pnc.domain.dto.request.article;

import com.example.parcial2pnc.domain.enums.MagicType;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateArticleRequest {
    private String name;
    private MagicType type;
    private BigDecimal price;
    private UUID providerId;
}
