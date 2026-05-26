package com.example.parcial2pnc.domain.dto.response.provider;
import com.example.parcial2pnc.domain.enums.MagicType;
import lombok.*;

import java.util.UUID;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class ProviderResponse {
    private UUID id;
    private String name;
    private MagicType type;
}
