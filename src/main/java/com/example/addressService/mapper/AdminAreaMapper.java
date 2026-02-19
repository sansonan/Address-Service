package com.example.addressService.mapper;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.dto.AdminAreaCreateRequest;
import com.example.addressService.dto.AdminAreaResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface AdminAreaMapper {

    @Mapping(target = "path", source = "code", qualifiedByName = "buildPath")
    @Mapping(target = "createdAt" , ignore = true)
    @Mapping(target = "updatedAt" , ignore = true)
    @Mapping(target = "version", ignore = true)
    AdminArea toEntity(AdminAreaCreateRequest dto);

    @Named("buildPath")
    default List<String> buildPath(String code){
        if(code == null || code.isBlank()){
            return List.of();
        }
        String[] parts = code.split("_");
        List<String> result = new ArrayList<>(parts.length);
        StringBuilder acc = new StringBuilder();

        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                acc.append("_");
            }
            acc.append(parts[i]);
            result.add(acc.toString());
        }

        return result;
    }

    @Mapping(target = "createdAt" , ignore = true)
    @Mapping(target = "updatedAt" , ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "level", ignore = true)
    @Mapping(target = "code", ignore = true)
    @Mapping(target = "parentCode", ignore = true)
    @Mapping(target = "path", ignore = true)
    void update(@MappingTarget AdminArea target, AdminAreaCreateRequest dto);

    AdminAreaResponse toResponse(AdminArea entity);

}
