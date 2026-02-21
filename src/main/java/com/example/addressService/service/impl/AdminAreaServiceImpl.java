package com.example.addressService.service.impl;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.domain.enumeration.AdminLevel;
import com.example.addressService.dto.AdminAreaCreateRequest;
import com.example.addressService.dto.AdminAreaResponse;
import com.example.addressService.dto.AdminAreaUpdateRequest;
import com.example.addressService.exception.DuplicateAdminAreaException;
import com.example.addressService.exception.ParentNotFoundException;
import lombok.RequiredArgsConstructor;
import com.example.addressService.mapper.AdminAreaMapper;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.example.addressService.repository.AdminAreaRepository;
import com.example.addressService.service.AdminAreaService;
import com.example.addressService.validator.AdminAreaValidator;

@Service
@RequiredArgsConstructor
public class AdminAreaServiceImpl implements AdminAreaService {
    private final AdminAreaRepository adminAreaRepository;
    private final AdminAreaValidator validator;
    private final AdminAreaMapper mapper;

    @Override
    public Mono<AdminAreaResponse> create(AdminAreaCreateRequest dto) {
        return Mono.fromCallable(() -> {
            final AdminArea candidate = mapper.toEntity(dto);
            validator.validateAdminArea(candidate);
            return candidate;
        }).flatMap(candidate -> {
            return Mono.when(checkParentCodeExits(candidate), ensureCodeIsUnique(candidate))
                    .thenReturn(candidate)
                    .flatMap(c -> adminAreaRepository.save(c))
                    .map(mapper::toResponse)
            ;
        }) ;

    }
    //checkParentCodeExits
    private Mono<Void> checkParentCodeExits(final AdminArea candidate){
        if(candidate.getLevel() == AdminLevel.PROVINCE){
            return Mono.empty();
        }
        return adminAreaRepository.existsById(candidate.getParentCode())
                .flatMap(exists -> {
                    if(exists){
                        return Mono.empty();
                    }else {
                        return Mono.error(new ParentNotFoundException("Parent code not found: "+candidate.getParentCode()));
                    }
                });

    }

    // ensure code is unique
    private Mono<Void> ensureCodeIsUnique(final AdminArea candidate){
        return adminAreaRepository.existsById(candidate.getCode())
                .flatMap(exits -> {
                    if(exits){
                        return Mono.error(new DuplicateAdminAreaException("AdminArea  already exists: "+candidate.getCode()));
                    }else {
                        return Mono.empty();
                    }
                });
    }

    @Override
    public Mono<AdminAreaResponse> get(String code) {
        return null;
    }

    @Override
    public Mono<Void> delete(String code) {
        return null;
    }

    @Override
    public Mono<AdminAreaResponse> update(AdminAreaUpdateRequest dto) {
        return null;
    }

    @Override
    public Flux<AdminAreaResponse> list(AdminLevel level, String parentCode) {
        return null;
    }

    private Mono<Void> checkParentCodeExists(final AdminArea candidate){
        return null;
    }


}
