package com.finance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.finance.entity.FinancialRecord;
import com.finance.service.RecordService;

import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private RecordService service;

    @GetMapping("/summary")
    public Map<String, Double> getSummary(@RequestParam String role) {

        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        List<FinancialRecord> records = service.getAllRecords();

        double totalIncome = 0;
        double totalExpense = 0;

        for (FinancialRecord r : records) {
            if ("INCOME".equalsIgnoreCase(r.getType())) {
                totalIncome += r.getAmount();
            } else if ("EXPENSE".equalsIgnoreCase(r.getType())) {
                totalExpense += r.getAmount();
            }
        }

        double netBalance = totalIncome - totalExpense;

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", totalIncome);
        result.put("totalExpense", totalExpense);
        result.put("netBalance", netBalance);

        return result;
    }
}