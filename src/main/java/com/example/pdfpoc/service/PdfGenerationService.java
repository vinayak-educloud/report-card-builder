package com.example.pdfpoc.service;

import com.example.pdfpoc.dto.PdfGenerationRecordDto;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PdfGenerationService {

    private final Map<String, PdfGenerationRecordDto> recordStore = new ConcurrentHashMap<>();

    public PdfGenerationRecordDto createRecord(PdfGenerationRecordDto record) {
        if (record.getId() == null) {
            record.setId("pdf_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000));
        }
        recordStore.put(record.getId(), record);
        return record;
    }

    public List<PdfGenerationRecordDto> getAllRecords() {
        return new ArrayList<>(recordStore.values());
    }

    public List<PdfGenerationRecordDto> getByTemplateType(String templateType) {
        return recordStore.values().stream()
                .filter(r -> r.getTemplateType() != null && r.getTemplateType().equalsIgnoreCase(templateType))
                .toList();
    }

    public PdfGenerationRecordDto getById(String id) {
        return recordStore.get(id);
    }

    public PdfGenerationRecordDto toggleLock(String id) {
        PdfGenerationRecordDto record = recordStore.get(id);
        if (record != null) {
            record.setLocked(!record.isLocked());
            record.setUpdatedAt(LocalDateTime.now());
        }
        return record;
    }

    public boolean deleteRecord(String id) {
        return recordStore.remove(id) != null;
    }

    public int deleteBulk(List<String> ids) {
        int count = 0;
        for (String id : ids) {
            if (recordStore.remove(id) != null) {
                count++;
            }
        }
        return count;
    }
}
