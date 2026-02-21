package com.example.addressService.mapper;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.dto.AdminAreaCreateRequest;
import com.example.addressService.dto.AdminAreaResponse;
import org.mapstruct.*;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE,
nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AdminAreaMapper {

    @Mapping(target = "path", source = "code", qualifiedByName = "buildPath")
    AdminArea toEntity(AdminAreaCreateRequest dto);

    @Named("buildPath")
    default List<String> buildPath(String code) {

        if (code == null || code.isBlank()) {
            return List.of();
        }

        final String trimmed = code.trim();
        final int len = trimmed.length();

        // must follow 2-digit rule
        if (len % 2 != 0 || len > 8) {
            return List.of(trimmed);
        }

        List<String> path = new ArrayList<>();

        // build from root to current level
        for (int i = 2; i <= len; i += 2) {
            path.add(trimmed.substring(0, i));
        }

        return path;
    }


    void update(@MappingTarget AdminArea target, AdminAreaCreateRequest dto);

    AdminAreaResponse toResponse(AdminArea entity);

}
