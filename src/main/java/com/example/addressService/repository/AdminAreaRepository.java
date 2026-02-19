package com.example.addressService.repository;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.domain.enumeration.AdminLevel;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AdminAreaRepository extends ReactiveMongoRepository<AdminArea, String> {
    Flux<AdminArea> findByLevel(AdminLevel level, Sort sort);
    Flux<AdminArea> findByParentCode(String parentCode, Sort sort);
    Flux<AdminArea> findByLevelAndParentCode(AdminLevel level, String parentCode, Sort sort);
    Mono<Boolean> existsByParentCode(String parentCode);

}

