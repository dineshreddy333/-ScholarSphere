package com.scholarsphere.access.repository;

import com.scholarsphere.access.entity.AccessRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccessRepository extends JpaRepository<AccessRecord, Long> {

    Optional<AccessRecord> findByUserIdAndContentId(Long userId, Long contentId);
}