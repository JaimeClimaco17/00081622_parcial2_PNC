package com.example.parcial2pnc.domain.dto.request.article;

import com.example.parcial2pnc.domain.enums.MagicType;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateArticleRequest {
    private String name;
    private MagicType type;
    private BigDecimal price;
    private Long providerId;
}
