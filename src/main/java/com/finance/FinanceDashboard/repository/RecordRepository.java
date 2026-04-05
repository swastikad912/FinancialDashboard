package com.finance.FinanceDashboard.repository;

import com.finance.FinanceDashboard.entity.FinancialRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {
}
