package com.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.finance.entity.FinancialRecord;

public interface RecordRepository extends JpaRepository<FinancialRecord, Long> {
}