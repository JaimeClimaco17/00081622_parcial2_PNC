package com.example.parcial2pnc.domain.dto.response.article;

import lombok.*;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleResponse {
    private UUID id;
    private String name;
    private Enum type;
    private Integer provider;
    private Float price;
}
