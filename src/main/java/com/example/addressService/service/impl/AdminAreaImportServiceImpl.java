package com.example.addressService.service.impl;

import com.example.addressService.domain.AdminArea;
import com.example.addressService.domain.enumeration.Outcome;
import com.example.addressService.dto.*;
import com.example.addressService.helper.ImportAccumulator;
import com.example.addressService.helper.RowErrorClassifier;
import com.example.addressService.mapper.AdminAreaMapper;
import com.example.addressService.mapper.ParsedRowMapper;
import com.example.addressService.mapper.UploadSummaryMapper;
import com.example.addressService.service.AdminAreaImportService;
import com.example.addressService.service.AdminAreaService;
import com.example.addressService.service.ExcelAdminAreaParser;
import com.example.addressService.validator.AdminAreaValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import java.util.concurrent.atomic.AtomicInteger;


@Service
@RequiredArgsConstructor
public class AdminAreaImportServiceImpl implements AdminAreaImportService {
    private final ExcelAdminAreaParser parser;
    private final ParsedRowMapper parsedRowMapper;
    private final AdminAreaMapper adminAreaMapper;
    private final AdminAreaValidator validator;
    private final AdminAreaService adminAreaService;
    private final RowErrorClassifier rowErrorClassifier;
    private final UploadSummaryMapper uploadSummaryMapper;

    @Override
    public Mono<UploadSummary> importExcel(FilePart file, boolean dryRun) {

        return parser.parse(file)
                .sort(ParsedRow.BY_DEPTH)
                .concatMap(row -> handleRow(row, dryRun))
                .reduce(new ImportAccumulator(), ImportAccumulator :: accumulate)
                .map(uploadSummaryMapper::toUploadSummary);

    }


    private Mono<RowResult> handleRow(final ParsedRow row, boolean dryRun){
        AdminAreaCreateRequest createRequest = parsedRowMapper.toCreateRequest(row);
        return validate(createRequest)
                .then(maybeCreate(createRequest, dryRun))
                .map(ok -> RowResult.inserted())
                .onErrorResume(ex -> {
                    final Outcome outcome = rowErrorClassifier.classify(ex);
                    final String msg = rowErrorClassifier.safeMessage(ex);
                    RowError error = new RowError(row.lineNumber(),row.code(), msg);
                    return Mono.just(RowResult.error(outcome, error));
                });

    }

    private Mono<Boolean> maybeCreate(final AdminAreaCreateRequest req, boolean dryRun){
        if(dryRun){
            return Mono.just(Boolean.TRUE);
        }
        return adminAreaService.create(req).thenReturn(Boolean.TRUE);
    }

    private Mono<Void> validate(final AdminAreaCreateRequest req){
        return Mono.fromRunnable(() -> {
            AdminArea adminArea = adminAreaMapper.toEntity(req);
            validator.validateAdminArea(adminArea);

                }
        );
    }

}
