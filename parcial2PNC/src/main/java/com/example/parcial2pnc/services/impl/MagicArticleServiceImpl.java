package com.example.parcial2pnc.services.impl;

import com.example.parcial2pnc.common.mappers.MagicArticleMapper;
import com.example.parcial2pnc.domain.dto.request.article.CreateArticleRequest;
import com.example.parcial2pnc.domain.dto.request.article.UpdateArticleRequest;
import com.example.parcial2pnc.domain.dto.response.article.ArticleResponse;
import com.example.parcial2pnc.domain.entities.MagicArticle;
import com.example.parcial2pnc.domain.entities.MagicProvider;
import com.example.parcial2pnc.domain.enums.MagicType;
import com.example.parcial2pnc.exceptions.BusinessRuleException;
import com.example.parcial2pnc.exceptions.ConflictException;
import com.example.parcial2pnc.exceptions.ResourceNotFoundException;
import com.example.parcial2pnc.repositories.MagicArticleRepository;
import com.example.parcial2pnc.repositories.MagicProviderRepository;
import com.example.parcial2pnc.services.MagicArticleService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MagicArticleServiceImpl implements MagicArticleService {

    private final MagicArticleRepository articleRepository;
    private final MagicProviderRepository providerRepository;
    private final MagicArticleMapper articleMapper;

    @Override
    @Transactional
    public ArticleResponse create(CreateArticleRequest request) {
        if (articleRepository.existsByNameIgnoreCase(request.getName()))
            throw new ConflictException("An article with that name already exists.");

        MagicProvider provider = providerRepository.findById(request.getProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found."));

        if (!provider.getType().equals(request.getType()))
            throw new BusinessRuleException(
                    "Provider type (" + provider.getType() + ") does not match article type (" + request.getType() + ").");

        MagicArticle article = MagicArticle.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .provider(provider)
                .build();

        return articleMapper.toDto(articleRepository.save(article));
    }

    @Override
    public List<ArticleResponse> getAll(MagicType category, Long providerId, BigDecimal maxPrice) {
        List<MagicArticle> results;

        if (category != null && providerId != null && maxPrice != null)
            results = articleRepository.findByTypeAndProviderIdAndPriceLessThanEqual(category, providerId, maxPrice);
        else if (category != null && providerId != null)
            results = articleRepository.findByTypeAndProviderId(category, providerId);
        else if (category != null && maxPrice != null)
            results = articleRepository.findByTypeAndPriceLessThanEqual(category, maxPrice);
        else if (providerId != null && maxPrice != null)
            results = articleRepository.findByProviderIdAndPriceLessThanEqual(providerId, maxPrice);
        else if (category != null)
            results = articleRepository.findByType(category);
        else if (providerId != null)
            results = articleRepository.findByProviderId(providerId);
        else if (maxPrice != null)
            results = articleRepository.findByPriceLessThanEqual(maxPrice);
        else
            results = articleRepository.findAll();

        return results.stream().map(articleMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ArticleResponse getById(Long id) {
        return articleMapper.toDto(findOrThrow(id));
    }

    @Override
    @Transactional
    public ArticleResponse update(Long id, UpdateArticleRequest request) {
        MagicArticle article = findOrThrow(id);

        if (request.getName() != null) {
            boolean nameConflict = articleRepository.existsByNameIgnoreCase(request.getName())
                    && !article.getName().equalsIgnoreCase(request.getName());
            if (nameConflict)
                throw new ConflictException("Another article with that name already exists.");
            article.setName(request.getName());
        }

        if (request.getPrice() != null) article.setPrice(request.getPrice());

        // Si cambia tipo o proveedor, revalidar compatibilidad
        MagicType newType = request.getType() != null ? request.getType() : article.getType();
        MagicProvider newProvider = article.getProvider();

        if (request.getProviderId() != null) {
            newProvider = providerRepository.findById(request.getProviderId())
                    .orElseThrow(() -> new ResourceNotFoundException("Provider not found."));
        }

        if (!newProvider.getType().equals(newType))
            throw new BusinessRuleException(
                    "Provider type (" + newProvider.getType() + ") does not match article type (" + newType + ").");

        article.setType(newType);
        article.setProvider(newProvider);

        return articleMapper.toDto(articleRepository.save(article));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        findOrThrow(id);
        articleRepository.deleteById(id);
    }

    private MagicArticle findOrThrow(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found."));
    }
}
