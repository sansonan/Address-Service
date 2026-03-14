package com.example.addressService.service;

import com.example.addressService.dto.ParsedRow;
import org.springframework.http.codec.multipart.FilePart;
import reactor.core.publisher.Flux;



public interface ExcelAdminAreaParser {
    Flux<ParsedRow> parse(FilePart file);
}
