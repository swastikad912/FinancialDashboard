package com.finance.FinanceDashboard.controller;

import com.finance.FinanceDashboard.entity.FinancialRecord;
import com.finance.FinanceDashboard.entity.Role;
import com.finance.FinanceDashboard.service.RecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordController {

    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    @PostMapping
    public FinancialRecord createRecord(@RequestBody FinancialRecord record,
                                        @RequestParam Role role) {
        return recordService.createRecord(record, role);
    }

    @GetMapping
    public List<FinancialRecord> getAllRecords(@RequestParam Role role) {
        return recordService.getAllRecords(role);
    }

    @PutMapping("/{id}")
    public FinancialRecord updateRecord(@PathVariable Long id,
                                        @RequestBody FinancialRecord record,
                                        @RequestParam Role role) {
        return recordService.updateRecord(id, record, role);
    }

    @DeleteMapping("/{id}")
    public void deleteRecord(@PathVariable Long id,
                             @RequestParam Role role) {
        recordService.deleteRecord(id, role);
    }
}
