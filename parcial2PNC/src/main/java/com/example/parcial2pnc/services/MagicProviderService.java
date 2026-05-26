package com.example.parcial2pnc.services;

import com.example.parcial2pnc.domain.dto.request.provider.CreateProviderRequest;
import com.example.parcial2pnc.domain.dto.request.provider.UpdateProviderRequest;
import com.example.parcial2pnc.domain.dto.response.provider.ProviderResponse;

import java.util.UUID;

public interface MagicProviderService {
    ProviderResponse create(CreateProviderRequest request);
    ProviderResponse getById(UUID id);
    ProviderResponse update(UUID id, UpdateProviderRequest request);
    void delete(UUID id);
}