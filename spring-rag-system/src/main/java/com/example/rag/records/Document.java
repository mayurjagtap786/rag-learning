
package com.example.rag.records;

public record Document(

        Long id,
        String documentId,
        String description,
        String mimeType,
        String content,
        String checksum,
        Integer version,
        String createdAt,
        String updatedAt
) {}
