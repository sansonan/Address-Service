package com.example.addressService.mapper;

import com.example.addressService.dto.AdminAreaCreateRequest;
import com.example.addressService.dto.ParsedRow;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParsedRowMapper {
    AdminAreaCreateRequest toCreateRequest(ParsedRow row);

}
