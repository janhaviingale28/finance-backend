package com.finance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.finance.entity.FinancialRecord;
import com.finance.service.RecordService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private RecordService service;

    // CREATE (ADMIN only)
    @PostMapping("/records")
    public Object create(@RequestBody FinancialRecord record,
                         @RequestParam String role) {

        if (!"ADMIN".equals(role)) {
            return "Access Denied - Only ADMIN can create records";
        }

        if (record.getAmount() == null || record.getAmount() <= 0) {
            return "Invalid amount";
        }

        if (record.getType() == null) {
            return "Type required";
        }

        return service.createRecord(record);
    }

    // READ (All roles)
    @GetMapping("/records")
    public List<FinancialRecord> getAll(@RequestParam String role) {

        if ("ADMIN".equals(role) || "ANALYST".equals(role) || "VIEWER".equals(role)) {
            return service.getAllRecords();
        }

        throw new RuntimeException("Access Denied");
    }
}