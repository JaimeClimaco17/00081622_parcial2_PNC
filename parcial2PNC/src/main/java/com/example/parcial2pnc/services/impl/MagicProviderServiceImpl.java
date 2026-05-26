package com.example.parcial2pnc.services.impl;

import com.example.parcial2pnc.common.mappers.MagicProviderMapper;
import com.example.parcial2pnc.domain.dto.request.provider.CreateProviderRequest;
import com.example.parcial2pnc.domain.dto.request.provider.UpdateProviderRequest;
import com.example.parcial2pnc.domain.dto.response.provider.ProviderResponse;
import com.example.parcial2pnc.domain.entities.MagicProvider;
import com.example.parcial2pnc.exceptions.ConflictException;
import com.example.parcial2pnc.exceptions.ResourceNotFoundException;
import com.example.parcial2pnc.repositories.MagicArticleRepository;
import com.example.parcial2pnc.repositories.MagicProviderRepository;
import com.example.parcial2pnc.services.MagicProviderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MagicProviderServiceImpl implements MagicProviderService {

    private final MagicProviderRepository providerRepository;
    private final MagicArticleRepository articleRepository;
    private final MagicProviderMapper providerMapper;

    @Override
    @Transactional
    public ProviderResponse create(CreateProviderRequest request) {
        if (providerRepository.existsByNameIgnoreCase(request.getName()))
            throw new ConflictException("A provider with that name already exists.");

        return providerMapper.toDto(
                providerRepository.save(providerMapper.toEntity(request))
        );
    }

    @Override
    public ProviderResponse getById(UUID id) {
        return providerMapper.toDto(findOrThrow(id));
    }

    @Override
    @Transactional
    public ProviderResponse update(UUID id, UpdateProviderRequest request) {
        MagicProvider provider = findOrThrow(id);

        if (request.getName() != null) {
            boolean nameConflict = providerRepository.existsByNameIgnoreCase(request.getName())
                    && !provider.getName().equalsIgnoreCase(request.getName());
            if (nameConflict)
                throw new ConflictException("Another provider with that name already exists.");
            provider.setName(request.getName());
        }
        if (request.getType() != null) provider.setType(request.getType());

        return providerMapper.toDto(providerRepository.save(provider));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        findOrThrow(id);
        if (articleRepository.existsByProviderId(id))
            throw new ConflictException("Cannot delete provider: it has articles assigned.");
        providerRepository.deleteById(id);
    }

    private MagicProvider findOrThrow(UUID id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found."));
    }
}