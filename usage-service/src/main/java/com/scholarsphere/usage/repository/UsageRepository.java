package com.scholarsphere.usage.repository;

import com.scholarsphere.usage.entity.UsageRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsageRepository extends JpaRepository<UsageRecord, Long> {

}