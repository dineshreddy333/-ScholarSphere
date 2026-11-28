package com.scholarsphere.content.controller;

import com.scholarsphere.content.client.UsageClient;
import java.util.Map;
import com.scholarsphere.content.entity.Content;
import com.scholarsphere.content.service.ContentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/content")
public class ContentController {

    private final ContentService contentService;
    private final UsageClient usageClient;
    public ContentController(
            ContentService contentService,
            UsageClient usageClient) {

        this.contentService = contentService;
        this.usageClient = usageClient;
    }
    
    @PostMapping("/{id}/read")
    public ResponseEntity<?> readContent(
            @PathVariable Long id,
            @RequestBody Map<String, Object> request) {

        Content content = contentService.getContentById(id)
                .orElse(null);

        if (content == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> usage = Map.of(
                "userId", request.get("userId"),
                "contentId", id,
                "duration", request.get("duration")
        );

        Map<String, Object> usageResponse =
                usageClient.recordUsage(usage);

        return ResponseEntity.ok(
                Map.of(
                        "content", content,
                        "usage", usageResponse
                )
        );
    }

    @GetMapping
    public List<Content> getAllContents() {
        return contentService.getAllContents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Content> getContentById(@PathVariable Long id) {
        return contentService.getContentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Content> createContent(@RequestBody Content content) {
        return ResponseEntity.ok(contentService.createContent(content));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Content> updateContent(
            @PathVariable Long id,
            @RequestBody Content content) {

        Content updated = contentService.updateContent(id, content);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContent(@PathVariable Long id) {

        if (!contentService.deleteContent(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/instance")
    public Map<String, Object> getInstanceInfo(
            jakarta.servlet.http.HttpServletRequest request) {
        return Map.of(
            "service", "content-service",
            "port", request.getLocalPort()
        );
    }
    
}