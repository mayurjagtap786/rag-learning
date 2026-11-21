package com.example.rag.ingestion;

import com.example.rag.repository.DocumentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.stream.Stream;

@Component
public class DocumentIngestionRunner implements CommandLineRunner {

    private final Logger log = LoggerFactory.getLogger(DocumentIngestionRunner.class);

    private final DocumentRepository documentRepository;
    public DocumentIngestionRunner(DocumentRepository documentRepository){
        this.documentRepository = documentRepository;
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
            log.info("File Name: {}",path.getFileName());
            log.info("Path: {}",path);
            log.info("Content");
            log.info(content);
        }catch(IOException ioException){
            log.error("Exception occurred while reading documents {}", ioException.getMessage());
            ioException.printStackTrace();
        }
    }
}