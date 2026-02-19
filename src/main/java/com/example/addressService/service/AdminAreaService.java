package com.example.addressService.service;

import com.example.addressService.domain.enumeration.AdminLevel;
import com.example.addressService.dto.AdminAreaCreateRequest;
import com.example.addressService.dto.AdminAreaResponse;
import com.example.addressService.dto.AdminAreaUpdateRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AdminAreaService {
    Mono<AdminAreaResponse> create(AdminAreaCreateRequest dto);
    Mono<AdminAreaResponse> get(String code);
    Mono<Void> delete(String code);
    Mono<AdminAreaResponse> update(AdminAreaUpdateRequest dto);
    Flux<AdminAreaResponse> list(AdminLevel level, String parentCode);
}
