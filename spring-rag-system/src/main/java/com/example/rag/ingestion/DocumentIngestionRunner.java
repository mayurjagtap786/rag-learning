package com.example.rag.ingestion;

import com.example.rag.chunking.FixedSizeChunker;
import com.example.rag.embedding.EmbeddingUtils;
import com.example.rag.entity.Document;
import com.example.rag.repository.DocumentRepository;
import com.example.rag.repository.VectorRepository;
import com.example.rag.service.ChunkPersistenceService;
import com.example.rag.service.EmbeddingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

@Component
public class DocumentIngestionRunner implements CommandLineRunner {

    private final Logger log = LoggerFactory.getLogger(DocumentIngestionRunner.class);

    private final DocumentRepository documentRepository;
    private final FixedSizeChunker fixedSizeChunker;
    private final ChunkPersistenceService chunkPersistenceService;
    private final EmbeddingService embeddingService;
    private final VectorRepository vectorRepository;

    public DocumentIngestionRunner(DocumentRepository documentRepository, FixedSizeChunker fixedSizeChunker, ChunkPersistenceService chunkPersistenceService, EmbeddingService embeddingService, VectorRepository vectorRepository){
        this.documentRepository = documentRepository;
        this.fixedSizeChunker = fixedSizeChunker;
        this.chunkPersistenceService = chunkPersistenceService;
        this.embeddingService = embeddingService;
        this.vectorRepository = vectorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Path folderPath = Path.of("documents");
        if(!Files.exists(folderPath)){
           log.info("Document folder is not present at specified path");
           return;
        }

        try(Stream<Path> paths = Files.walk(folderPath)){
            paths.filter(Files::isRegularFile)
                    .filter(path-> {
                        String fileName = path.getFileName().toString().toLowerCase(Locale.ROOT);
                       return  fileName.endsWith(".md") || fileName.endsWith(".txt") ;
                    })
                    .forEach(this::readDocuments);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void readDocuments(Path path){

        try{
            String content = Files.readString(path, StandardCharsets.UTF_8);
            String fileName = path.getFileName().toString();
            log.info("File Name: {}",fileName);
            log.info("Path: {}",path);
            log.info("Content");
            log.info(content);

            String documentId = Path.of("documents")
                    .toAbsolutePath()
                    .normalize()
                    .relativize(path.toAbsolutePath().normalize())
                    .toString()
                    .replace("\\","/");

            String mimetype = "text/markdown";

            if(fileName.toLowerCase().endsWith(".txt")){
                mimetype = "text/plain";
            }
            // Save documents
            Document document = new Document(2L,documentId,fileName,mimetype,content,"",1, LocalDateTime.now().toString(),LocalDateTime.now().toString());
            documentRepository.save(document);

            // create chunks
            List<String> chunks = fixedSizeChunker.chunkDocument(content);

            // save chunks
            chunkPersistenceService.replaceChunk(documentId, chunks);

            //  save embeddings
//            float[] vector = new float[0];
//            for(String chunk : chunks){
//                 vector = embeddingService.generateEmbedding(chunk);
//            }

        }catch(IOException ioException){
            log.error("Exception occurred while reading documents {}", ioException.getMessage());
            ioException.printStackTrace();
        }
    }
}