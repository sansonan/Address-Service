package com.example.addressService.service;

import com.example.addressService.dto.UploadSummary;
import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Mono;

public interface AdminAreaImportService {
    Mono<UploadSummary> importExcel(FilePart file, boolean dryRun);
}
