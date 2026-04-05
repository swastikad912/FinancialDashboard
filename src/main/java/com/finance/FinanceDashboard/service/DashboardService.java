package com.finance.FinanceDashboard.service;

import com.finance.FinanceDashboard.entity.FinancialRecord;
import com.finance.FinanceDashboard.entity.RecordType;
import com.finance.FinanceDashboard.repository.RecordRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final RecordRepository recordRepository;

    public DashboardService(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    public Map<String, Double> getSummary() {

        List<FinancialRecord> records = recordRepository.findAll();

        double totalIncome = 0;
        double totalExpense = 0;

        for (FinancialRecord r : records) {
            if (r.getType() == RecordType.INCOME) {
                totalIncome += r.getAmount();
            } else {
                totalExpense += r.getAmount();
            }
        }

        double netBalance = totalIncome - totalExpense;

        Map<String, Double> summary = new HashMap<>();
        summary.put("totalIncome", totalIncome);
        summary.put("totalExpense", totalExpense);
        summary.put("netBalance", netBalance);

        return summary;
    }
}
