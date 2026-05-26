package com.example.parcial2pnc.repositories;

import com.example.parcial2pnc.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MagicProviderRepository extends JpaRepository<MagicProvider, Long> {
    Optional<MagicProvider> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}