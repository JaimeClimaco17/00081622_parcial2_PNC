package com.example.parcial2pnc.common.mappers;

import com.example.parcial2pnc.domain.dto.request.provider.CreateProviderRequest;
import com.example.parcial2pnc.domain.dto.response.provider.ProviderResponse;
import com.example.parcial2pnc.domain.entities.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class MagicProviderMapper {

    public MagicProvider toEntity(CreateProviderRequest request) {
        return MagicProvider.builder()
                .name(request.getName())
                .type(request.getType())
                .build();
    }

    public ProviderResponse toDto(MagicProvider provider) {
        return ProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .type(provider.getType())
                .build();
    }
}