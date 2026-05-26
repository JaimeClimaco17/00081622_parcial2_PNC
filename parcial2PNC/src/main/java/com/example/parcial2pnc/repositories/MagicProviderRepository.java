package com.example.parcial2pnc.repositories;

import com.example.parcial2pnc.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MagicProviderRepository extends JpaRepository<MagicProvider, UUID> {
    Optional<MagicProvider> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}