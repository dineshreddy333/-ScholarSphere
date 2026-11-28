package com.scholarsphere.content.service;

import com.scholarsphere.content.entity.Content;
import com.scholarsphere.content.repository.ContentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContentService {

    private final ContentRepository contentRepository;

    public ContentService(ContentRepository contentRepository) {
        this.contentRepository = contentRepository;
    }

    public List<Content> getAllContents() {
        return contentRepository.findAll();
    }

    public Optional<Content> getContentById(Long id) {
        return contentRepository.findById(id);
    }

    public Content createContent(Content content) {
        return contentRepository.save(content);
    }

    public Content updateContent(Long id, Content content) {
        return contentRepository.findById(id)
                .map(existing -> {
                    existing.setTitle(content.getTitle());
                    existing.setType(content.getType());
                    existing.setAuthor(content.getAuthor());
                    return contentRepository.save(existing);
                })
                .orElse(null);
    }

    public boolean deleteContent(Long id) {
        if (!contentRepository.existsById(id)) {
            return false;
        }

        contentRepository.deleteById(id);
        return true;
    }
}