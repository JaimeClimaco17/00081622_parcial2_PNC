package com.example.parcial2pnc.repositories;

import com.example.parcial2pnc.domain.entities.MagicArticle;
import com.example.parcial2pnc.domain.enums.MagicType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MagicArticleRepository extends JpaRepository<MagicArticle, UUID> {
    boolean existsByNameIgnoreCase(String name);
    boolean existsByProviderId(UUID providerId);
    List<MagicArticle> findByTypeAndProviderIdAndPriceLessThanEqual(
            MagicType type, UUID providerId, BigDecimal maxPrice);
    List<MagicArticle> findByType(MagicType type);
    List<MagicArticle> findByProviderId(UUID providerId);
    List<MagicArticle> findByPriceLessThanEqual(BigDecimal maxPrice);
    List<MagicArticle> findByTypeAndProviderId(MagicType type, UUID providerId);
    List<MagicArticle> findByTypeAndPriceLessThanEqual(MagicType type, BigDecimal maxPrice);
    List<MagicArticle> findByProviderIdAndPriceLessThanEqual(UUID providerId, BigDecimal maxPrice);
}
