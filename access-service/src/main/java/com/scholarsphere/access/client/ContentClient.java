package com.scholarsphere.access.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "content-service")
public interface ContentClient {

    @PostMapping("/api/content/{id}/read")
    Map<String, Object> readContent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request);
}