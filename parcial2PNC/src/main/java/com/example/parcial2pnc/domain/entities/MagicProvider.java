package com.example.parcial2pnc.domain.entities;

import com.example.parcial2pnc.domain.enums.MagicType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "magic_provider")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MagicProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name", unique = true, nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private MagicType type;
}
