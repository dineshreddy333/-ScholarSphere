package com.scholarsphere.content.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "usage-service")
public interface UsageClient {

    @PostMapping("/api/usage")
    Map<String, Object> recordUsage(@RequestBody Map<String, Object> usage);
}