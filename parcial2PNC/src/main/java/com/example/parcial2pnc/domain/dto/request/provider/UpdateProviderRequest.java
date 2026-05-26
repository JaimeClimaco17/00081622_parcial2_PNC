package com.example.parcial2pnc.domain.dto.request.provider;

import com.example.parcial2pnc.domain.enums.MagicType;
import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class UpdateProviderRequest {
    private String name;
    private MagicType type;
}