package com.scholarsphere.access.service;

import com.scholarsphere.access.entity.AccessRecord;
import com.scholarsphere.access.repository.AccessRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccessService {

    private final AccessRepository accessRepository;

    public AccessService(AccessRepository accessRepository) {
        this.accessRepository = accessRepository;
    }

    public List<AccessRecord> getAllAccessRecords() {
        return accessRepository.findAll();
    }

    public AccessRecord createAccess(AccessRecord accessRecord) {
        return accessRepository.save(accessRecord);
    }

    public Optional<AccessRecord> checkAccess(Long userId, Long contentId) {
        return accessRepository.findByUserIdAndContentId(userId, contentId);
    }

    public AccessRecord updateAccess(Long id, AccessRecord accessRecord) {
        return accessRepository.findById(id)
                .map(existing -> {
                    existing.setUserId(accessRecord.getUserId());
                    existing.setContentId(accessRecord.getContentId());
                    existing.setAccessStatus(accessRecord.getAccessStatus());
                    return accessRepository.save(existing);
                })
                .orElse(null);
    }

    public boolean deleteAccess(Long id) {
        if (!accessRepository.existsById(id)) {
            return false;
        }

        accessRepository.deleteById(id);
        return true;
    }
}