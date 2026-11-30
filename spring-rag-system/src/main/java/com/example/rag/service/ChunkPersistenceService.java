package com.example.rag.service;

import com.example.rag.repository.ChunkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ChunkPersistenceService {

    private final ChunkRepository chunkRepository;

    public ChunkPersistenceService(ChunkRepository chunkRepository) {
        this.chunkRepository = chunkRepository;
    }

    @Transactional
    public void replaceChunk(String documentId, List<String> chunks){
        chunkRepository.deleteChunkByDocumentId(documentId);
        chunkRepository.saveChunks(documentId,chunks);
    }
}
