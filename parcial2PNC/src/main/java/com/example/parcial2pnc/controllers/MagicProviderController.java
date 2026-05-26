package com.example.parcial2pnc.controllers;

import com.example.parcial2pnc.domain.dto.request.provider.CreateProviderRequest;
import com.example.parcial2pnc.domain.dto.request.provider.UpdateProviderRequest;
import com.example.parcial2pnc.domain.dto.response.GeneralResponse;
import com.example.parcial2pnc.services.MagicProviderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/providers")
@RequiredArgsConstructor
public class MagicProviderController {

    private final MagicProviderService providerService;

    @PostMapping
    public ResponseEntity<GeneralResponse> create(@Valid @RequestBody CreateProviderRequest request) {
        return buildResponse(HttpStatus.CREATED, "Proveedor creado con exito",
                providerService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getById(@PathVariable UUID id) {
        return buildResponse(HttpStatus.OK, "Proveedor generado con exito",
                providerService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> update(@PathVariable UUID id, @RequestBody UpdateProviderRequest request) {
        return buildResponse(HttpStatus.OK, "Proveedor actualizado con exito",
                providerService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> delete(@PathVariable UUID id) {
        providerService.delete(id);
        return buildResponse(HttpStatus.OK, "Proveedor borrado con exito", null);
    }

    private ResponseEntity<GeneralResponse> buildResponse(HttpStatus status, String message, Object data) {
        String uri = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPath();
        return ResponseEntity.status(status)
                .body(GeneralResponse.builder()
                        .status(status.value())
                        .message(message)
                        .time(LocalDateTime.now())
                        .uri(uri)
                        .data(data)
                        .build());
    }
}