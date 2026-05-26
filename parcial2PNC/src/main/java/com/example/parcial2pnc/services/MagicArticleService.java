package com.example.parcial2pnc.services;

import com.example.parcial2pnc.domain.dto.request.article.CreateArticleRequest;
import com.example.parcial2pnc.domain.dto.request.article.UpdateArticleRequest;
import com.example.parcial2pnc.domain.dto.response.article.ArticleResponse;
import com.example.parcial2pnc.domain.enums.MagicType;

import java.math.BigDecimal;
import java.util.List;

public interface MagicArticleService {
    ArticleResponse create(CreateArticleRequest request);
    List<ArticleResponse> getAll(MagicType category, Long providerId, BigDecimal maxPrice);
    ArticleResponse getById(Long id);
    ArticleResponse update(Long id, UpdateArticleRequest request);
    void delete(Long id);
}