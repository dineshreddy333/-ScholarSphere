package com.scholarsphere.usage.service;

import com.scholarsphere.usage.entity.UsageRecord;
import com.scholarsphere.usage.repository.UsageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsageService {

    private final UsageRepository usageRepository;

    public UsageService(UsageRepository usageRepository) {
        this.usageRepository = usageRepository;
    }

    public List<UsageRecord> getAllUsage() {
        return usageRepository.findAll();
    }

    public UsageRecord recordUsage(UsageRecord usageRecord) {
        return usageRepository.save(usageRecord);
    }

    public void deleteUsage(Long id) {
        usageRepository.deleteById(id);
    }
}