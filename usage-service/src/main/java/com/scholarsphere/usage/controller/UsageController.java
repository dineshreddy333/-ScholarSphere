package com.scholarsphere.usage.controller;

import com.scholarsphere.usage.entity.UsageRecord;
import com.scholarsphere.usage.service.UsageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usage")
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping
    public List<UsageRecord> getAllUsage() {
        return usageService.getAllUsage();
    }

    @PostMapping
    public ResponseEntity<UsageRecord> recordUsage(
            @RequestBody UsageRecord usageRecord) {

        return ResponseEntity.ok(
                usageService.recordUsage(usageRecord)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsage(@PathVariable Long id) {

        usageService.deleteUsage(id);

        return ResponseEntity.noContent().build();
    }
}