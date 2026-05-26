package com.example.parcial2pnc.domain.dto.response.article;


import com.example.parcial2pnc.domain.dto.response.provider.ProviderResponse;
import com.example.parcial2pnc.domain.enums.MagicType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleResponse {
    private UUID id;
    private String name;
    private MagicType type;
    private BigDecimal price;
    private ProviderResponse provider;
}