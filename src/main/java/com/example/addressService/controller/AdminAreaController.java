package com.example.addressService.controller;

import com.example.addressService.dto.AdminAreaCreateRequest;
import com.example.addressService.dto.AdminAreaResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import com.example.addressService.service.AdminAreaService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin-areas")
public class AdminAreaController {
    private final AdminAreaService adminAreaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<AdminAreaResponse> create(@Valid @RequestBody AdminAreaCreateRequest request) {
        return adminAreaService.create(request);
    }
}
