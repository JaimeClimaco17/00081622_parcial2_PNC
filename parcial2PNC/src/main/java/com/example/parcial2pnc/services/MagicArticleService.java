package com.example.parcial2pnc.services;

import com.example.parcial2pnc.domain.dto.request.article.CreateArticleRequest;
import com.example.parcial2pnc.domain.dto.request.article.UpdateArticleRequest;
import com.example.parcial2pnc.domain.dto.response.article.ArticleResponse;
import com.example.parcial2pnc.domain.enums.MagicType;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface MagicArticleService {
    ArticleResponse create(CreateArticleRequest request);
    List<ArticleResponse> getAll(MagicType category, UUID providerId, BigDecimal maxPrice);
    ArticleResponse getById(UUID id);
    ArticleResponse update(UUID id, UpdateArticleRequest request);
    void delete(UUID id);
}