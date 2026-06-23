package com.mollanegash.insurance.content_manager.dto;

import java.time.LocalDateTime;
import com.mollanegash.insurance.content_manager.model.Document;

public record DocumentResponse(
    String id, 
    String title, // Fixed the spelling to 'title'
    String owner, 
    LocalDateTime createdAt
) {
    // This constructor handles the mapping from Entity to DTO
    public DocumentResponse(Document doc) {
        this(
            doc.getId(), 
            doc.getTitle(), 
            doc.getOwner(), 
            doc.getCreatedAt()
        );
    }
}