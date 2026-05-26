package com.example.parcial2pnc.controllers;

import com.example.parcial2pnc.domain.dto.request.article.CreateArticleRequest;
import com.example.parcial2pnc.domain.dto.request.article.UpdateArticleRequest;
import com.example.parcial2pnc.domain.dto.response.GeneralResponse;
import com.example.parcial2pnc.domain.enums.MagicType;
import com.example.parcial2pnc.services.MagicArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/artefacts")
@RequiredArgsConstructor
public class MagicArticleController {

    private final MagicArticleService articleService;

    @PostMapping
    public ResponseEntity<GeneralResponse> create(@Valid @RequestBody CreateArticleRequest request) {
        return buildResponse(HttpStatus.CREATED, "Articulo creado con exito",
                articleService.create(request));
    }

    @GetMapping
    public ResponseEntity<GeneralResponse> getAll(
            @RequestParam(required = false) MagicType category,
            @RequestParam(required = false) UUID provider,
            @RequestParam(required = false) BigDecimal maxPrice) {
        return buildResponse(HttpStatus.OK, "Articulos generados con exito",
                articleService.getAll(category, provider, maxPrice));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getById(@PathVariable UUID id) {
        return buildResponse(HttpStatus.OK, "Articulo generado con exito",
                articleService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> update(@PathVariable UUID id,
                                                  @RequestBody UpdateArticleRequest request) {
        return buildResponse(HttpStatus.OK, "Articulo actualizado con exito",
                articleService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> delete(@PathVariable UUID id) {
        articleService.delete(id);
        return buildResponse(HttpStatus.OK, "Articulo borrado con exito", null);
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