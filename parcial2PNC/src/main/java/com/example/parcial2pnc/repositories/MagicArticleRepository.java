package com.example.parcial2pnc.repositories;

import com.example.parcial2pnc.domain.entities.MagicArticle;
import com.example.parcial2pnc.domain.enums.MagicType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface MagicArticleRepository extends JpaRepository<MagicArticle, Long> {
    boolean existsByNameIgnoreCase(String name);
    boolean existsByProviderId(Long providerId);
    List<MagicArticle> findByTypeAndProviderIdAndPriceLessThanEqual(
            MagicType type, Long providerId, BigDecimal maxPrice);
    List<MagicArticle> findByType(MagicType type);
    List<MagicArticle> findByProviderId(Long providerId);
    List<MagicArticle> findByPriceLessThanEqual(BigDecimal maxPrice);
    List<MagicArticle> findByTypeAndProviderId(MagicType type, Long providerId);
    List<MagicArticle> findByTypeAndPriceLessThanEqual(MagicType type, BigDecimal maxPrice);
    List<MagicArticle> findByProviderIdAndPriceLessThanEqual(Long providerId, BigDecimal maxPrice);
}
