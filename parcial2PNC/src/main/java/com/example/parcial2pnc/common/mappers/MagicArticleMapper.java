package com.example.parcial2pnc.common.mappers;

import com.example.parcial2pnc.domain.dto.response.article.ArticleResponse;
import com.example.parcial2pnc.domain.entities.MagicArticle;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MagicArticleMapper {

    private final MagicProviderMapper providerMapper;

    public ArticleResponse toDto(MagicArticle article) {
        return ArticleResponse.builder()
                .id(article.getId())
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .provider(providerMapper.toDto(article.getProvider()))
                .build();
    }
}