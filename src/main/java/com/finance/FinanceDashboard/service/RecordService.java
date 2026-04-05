package com.finance.FinanceDashboard.service;

import com.finance.FinanceDashboard.entity.FinancialRecord;
import com.finance.FinanceDashboard.entity.Role;
import com.finance.FinanceDashboard.repository.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecordService {

    private final RecordRepository recordRepository;

    public RecordService(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    public FinancialRecord createRecord(FinancialRecord record, Role role) {
        if (role != Role.ADMIN) {
            throw new RuntimeException("Only ADMIN can create records");
        }
        return recordRepository.save(record);
    }


    public List<FinancialRecord> getAllRecords(Role role) {
        if (role == Role.VIEWER) {
            throw new RuntimeException("VIEWER cannot access records");
        }
        return recordRepository.findAll();
    }


    public FinancialRecord updateRecord(Long id, FinancialRecord updated, Role role) {
        if (role != Role.ADMIN) {
            throw new RuntimeException("Only ADMIN can update records");
        }

        Optional<FinancialRecord> existing = recordRepository.findById(id);

        if (existing.isEmpty()) {
            throw new RuntimeException("Record not found");
        }

        FinancialRecord record = existing.get();
        record.setAmount(updated.getAmount());
        record.setType(updated.getType());
        record.setCategory(updated.getCategory());
        record.setDate(updated.getDate());
        record.setDescription(updated.getDescription());

        return recordRepository.save(record);
    }

    public void deleteRecord(Long id, Role role) {
        if (role != Role.ADMIN) {
            throw new RuntimeException("Only ADMIN can delete records");
        }

        if (!recordRepository.existsById(id)) {
            throw new RuntimeException("Record not found");
        }

        recordRepository.deleteById(id);
    }
}
