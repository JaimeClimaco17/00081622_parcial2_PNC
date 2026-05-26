package com.example.parcial2pnc.services;

import com.example.parcial2pnc.domain.dto.request.provider.CreateProviderRequest;
import com.example.parcial2pnc.domain.dto.request.provider.UpdateProviderRequest;
import com.example.parcial2pnc.domain.dto.response.provider.ProviderResponse;

public interface MagicProviderService {
    ProviderResponse create(CreateProviderRequest request);
    ProviderResponse getById(Long id);
    ProviderResponse update(Long id, UpdateProviderRequest request);
    void delete(Long id);
}