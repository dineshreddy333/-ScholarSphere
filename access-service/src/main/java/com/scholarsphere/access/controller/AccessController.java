package com.scholarsphere.access.controller;
import com.scholarsphere.access.client.ContentClient;
import java.util.Map;
import com.scholarsphere.access.entity.AccessRecord;
import com.scholarsphere.access.service.AccessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/access")
public class AccessController {

    private final AccessService accessService;
    private final ContentClient contentClient;
    public AccessController(
            AccessService accessService,
            ContentClient contentClient) {

        this.accessService = accessService;
        this.contentClient = contentClient;
    }
    
    @PostMapping("/read/{userId}/{contentId}")
    public ResponseEntity<?> readContent(
            @PathVariable Long userId,
            @PathVariable Long contentId,
            @RequestBody Map<String, Object> request) {

        AccessRecord access =
                accessService.checkAccess(userId, contentId)
                        .orElse(null);

        if (access == null ||
                !"ALLOWED".equalsIgnoreCase(access.getAccessStatus())) {

            return ResponseEntity.status(403)
                    .body(Map.of(
                            "message",
                            "Access denied"
                    ));
        }

        Map<String, Object> response =
                contentClient.readContent(
                        contentId,
                        Map.of(
                                "userId", userId,
                                "duration", request.get("duration")
                        )
                );

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public List<AccessRecord> getAllAccess() {
        return accessService.getAllAccessRecords();
    }

    @PostMapping
    public ResponseEntity<AccessRecord> createAccess(
            @RequestBody AccessRecord accessRecord) {
        return ResponseEntity.ok(accessService.createAccess(accessRecord));
    }

    @GetMapping("/check/{userId}/{contentId}")
    public ResponseEntity<AccessRecord> checkAccess(
            @PathVariable Long userId,
            @PathVariable Long contentId) {

        return accessService.checkAccess(userId, contentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccessRecord> updateAccess(
            @PathVariable Long id,
            @RequestBody AccessRecord accessRecord) {

        AccessRecord updated =
                accessService.updateAccess(id, accessRecord);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccess(@PathVariable Long id) {

        if (!accessService.deleteAccess(id)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}