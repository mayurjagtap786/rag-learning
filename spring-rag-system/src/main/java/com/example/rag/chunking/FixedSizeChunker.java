package com.example.rag.chunking;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FixedSizeChunker {

    private static final int CHUNK_SIZE=200;
    private static final int OVERLAP=40;

    public List<String> chunkDocument(String content){

        List<String> chunks = new ArrayList<>();
        if(content==null || content.isBlank()){
            return chunks;
        }

        String[] words = content.trim().split("\\s+");

        int stepSize = CHUNK_SIZE - OVERLAP;

        for(int start =0; start< words.length; start+=stepSize){

            int end  = Math.min(start + CHUNK_SIZE, words.length);

            String chunk = String.join(" ", java.util.Arrays.copyOfRange(words, start,end));

            chunks.add(chunk);

            if(end == words.length){
                break;
            }
        }
        return chunks;
    }
}
