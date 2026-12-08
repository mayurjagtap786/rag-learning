package com.example.rag.ingestion;

import com.example.rag.chunking.FixedSizeChunker;
import com.example.rag.parser.MarkdownParser;
import com.example.rag.embedding.EmbeddingUtils;
import com.example.rag.records.Document;
import com.example.rag.chunking.DocumentChunk;
import com.example.rag.chunking.Chunk;
import com.example.rag.records.Section;
import com.example.rag.chunking.ChunkRepository;
import com.example.rag.repository.DocumentRepository;
import com.example.rag.repository.VectorRepository;
import com.example.rag.chunking.ChunkPersistenceService;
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

//@Component
public class DocumentIngestionRunner implements CommandLineRunner {

    private final Logger log = LoggerFactory.getLogger(DocumentIngestionRunner.class);

    private final DocumentRepository documentRepository;
    private final FixedSizeChunker fixedSizeChunker;
    private final EmbeddingService embeddingService;
    private final VectorRepository vectorRepository;
    private final MarkdownParser markdownParser;
    private final ChunkRepository chunkRepository;

    public DocumentIngestionRunner(DocumentRepository documentRepository, FixedSizeChunker fixedSizeChunker, ChunkPersistenceService chunkPersistenceService, EmbeddingService embeddingService, VectorRepository vectorRepository, MarkdownParser markdownParser, ChunkRepository chunkRepository){
        this.documentRepository = documentRepository;
        this.fixedSizeChunker = fixedSizeChunker;
        this.embeddingService = embeddingService;
        this.vectorRepository = vectorRepository;
        this.markdownParser = markdownParser;
        this.chunkRepository = chunkRepository;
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
            //log.info(content);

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
            Document document = new Document(null,documentId,fileName,mimetype,content,"",1, LocalDateTime.now().toString(),LocalDateTime.now().toString());
            documentRepository.save(document);

            // create chunks
            //List<String> chunks = fixedSizeChunker.chunkDocument(content);

            List<Section> sections = markdownParser.extractSection(content);
            //System.out.println("Total sections :"+sections.size());

                List<Chunk> chunks = fixedSizeChunker.chunkDocument(sections,documentId);

                for(Chunk chunk: chunks){
                    System.out.println(
                            "Document ID: " + chunk.documentId()
                                    + " | Chunk Index: " + chunk.chunkIndex()
                    );
                    DocumentChunk documentChunk = new DocumentChunk(
                            null,
                            chunk.documentId(),
                            chunk.chunkIndex(),
                            chunk.content(),
                            chunk.content().split("\\s+").length,
                            null,null,null,null,null
                    );
                    Long chunkId =  chunkRepository.save(documentChunk);

                    String embeddingText = buildEmbeddingText(chunk);

                    float[] vector = embeddingService.generateEmbedding(embeddingText);
                    byte[] embeddingBytes = EmbeddingUtils.toBytes(vector);

                    vectorRepository.saveEmbedding((long) chunk.chunkIndex(),embeddingBytes,"text-embedding-3-small",vector.length);

                    System.out.println("Chunk Index:"+ chunk.chunkIndex());
                    System.out.println("Vector Lenngth: "+vector.length);

                }




            // save chunks
            //chunkPersistenceService.replaceChunk(documentId, chunks);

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

    private String buildEmbeddingText(Chunk chunk){
        return chunk.heading() + "\n\n" + chunk.content();
    }
}