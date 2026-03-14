package com.example.addressService.service.impl;

import com.example.addressService.domain.enumeration.AdminLevel;
import com.example.addressService.dto.ParsedRow;
import com.example.addressService.service.ExcelAdminAreaParser;
import org.apache.poi.ss.usermodel.*;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.*;

/**
 * - we read the whole file content as bytes and then let Apache POI parse it
 * - we run blocking POI work on (boundedElastic)
 * - we normalize header to lowercase
 * - we use DataFormatter to get cell values as displayed text.
 */

@Component
public class ExcelAdminAreaParserImpl implements ExcelAdminAreaParser {
    private static final Set<String> REQUIRED_HEADERS = Set.of(
            "code", "level", "parentcode", "namekh", "nameen"
    );

    @Override
    public Flux<ParsedRow> parse(FilePart file) {
        return DataBufferUtils.join(file.content())
                .flatMapMany(buf ->{
                    try{
                        final byte [] bytes = toBytes(buf);
                        return parseBytes(bytes);
                    }
                    finally {
                        DataBufferUtils.release(buf);
                    }
                });
    }

    private byte[] toBytes(final DataBuffer buf) {
        final byte[] bytes = new byte[buf.readableByteCount()];
        buf.read(bytes);
        return bytes;
    }
    private Flux<ParsedRow> parseBytes(final byte[] bytes) {
        return Mono.fromCallable(() ->readRows(bytes))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable);
    }

    private List<ParsedRow> readRows (final byte[] bytes) throws IOException {
        final List<ParsedRow> out = new ArrayList<>();
        try(Workbook wb = WorkbookFactory.create(new ByteArrayInputStream(bytes))){
            final Sheet sheet = wb.getNumberOfSheets() > 0 ? wb.getSheetAt(0) : null;
            if (sheet == null) {
                throw new IllegalArgumentException("No sheet found");
            }
            final DataFormatter fmt = new DataFormatter(Locale.ROOT);
            final Row header = sheet.getRow(0);
            if(header == null) {
                throw new IllegalArgumentException("Missing header row");
            }
            final Map<String, Integer> idx = headerIndex(header, fmt);
            if(!idx.keySet().containsAll(REQUIRED_HEADERS)) {
                throw new IllegalArgumentException("Header must include: code , level , parentCode , nameKh , nameEn");
            }
            final int last = sheet.getLastRowNum();
            for(int r = 1; r <= last; r++) {
                final Row row = sheet.getRow(r);
                if(row == null) {
                    continue;
                }
                final String code = cell(row, idx.get("code"), fmt);
                final String level = cell(row, idx.get("level"), fmt);
                final String parent = cell(row, idx.get("parentcode"), fmt);
                final String nameKh = cell(row, idx.get("namekh"), fmt);
                final String nameEn = cell(row, idx.get("nameen"), fmt);
                if(isBlank(code) &&
                        isBlank(level) &&
                        isBlank(parent) &&
                        isBlank(nameKh) &&
                        isBlank(nameEn))
                {
                    continue;
                }
                final AdminLevel adminLevel = parseLevel(level);
                out.add(new ParsedRow(r +1, code, adminLevel, parent, nameKh, nameEn));
            }
        }
        return out;

    }
    private AdminLevel parseLevel(final String raw) {
        if(raw == null) {
            return null;
        }
        final String u = raw.trim().toUpperCase();
        for (AdminLevel lvl : AdminLevel.values()) {
            if(lvl.name().equalsIgnoreCase(u)) {
                return lvl;
            }
        }
        return null;
    }

    private Map<String, Integer> headerIndex(final Row header, final DataFormatter fmt) {
        final Map<String, Integer> idx = new HashMap<>();
        for (int col = 0; col < header.getLastCellNum(); col++) {
            final Cell cell = header.getCell(col);
            final String raw = cell != null ? fmt.formatCellValue(cell) : null;
            final String key = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
            if(!key.isBlank()) {
                idx.put(key, col);
            }
        }
        return idx;
    }
    private boolean isBlank(String s){
        return s == null || s.trim().isEmpty();
    }

    private String cell(final Row row, final Integer col, final DataFormatter fmt) {
        if(row == null || col == null) {
            return null;
        }
        final Cell cell = row.getCell(col);
        if(cell == null) {
            return null;
        }
        final String v = cell.getStringCellValue();
        if(v == null) {
            return null;
        }
        final String t = v.trim();
        if(t.isEmpty()) {
            return null;
        }
        return t;
    }
}
