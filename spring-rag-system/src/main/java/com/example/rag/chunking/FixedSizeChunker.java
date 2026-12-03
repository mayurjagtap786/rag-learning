package com.example.rag.chunking;

import com.example.rag.model.Chunk;
import com.example.rag.model.ChunkData;
import com.example.rag.model.Section;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FixedSizeChunker {

    private static final int CHUNK_SIZE=100;
    private static final int OVERLAP=40;

    public List<Chunk> chunkDocument(List<Section> sections,String documentId){

        List<Chunk> chunks = new ArrayList<>();

        for(Section section : sections){
            String[] words = section.content().trim().split("\\s+");

            int stepSize = CHUNK_SIZE - OVERLAP;

            for(int start =0; start< words.length; start+=stepSize){

                int end  = Math.min(start + CHUNK_SIZE, words.length);
                String chunkContent = String.join(" ", java.util.Arrays.copyOfRange(words, start,end));
                Chunk chunk = new Chunk(documentId,chunks.size(),section.heading(),chunkContent);

                chunks.add(chunk);
                if(end == words.length){
                    break;
                }
            }
        }
        return chunks;
    }
}