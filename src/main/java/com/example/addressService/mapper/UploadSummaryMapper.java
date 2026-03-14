package com.example.addressService.mapper;

import com.example.addressService.dto.UploadSummary;
import com.example.addressService.helper.ImportAccumulator;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UploadSummaryMapper {
    UploadSummary toUploadSummary(ImportAccumulator accumulator);
}
