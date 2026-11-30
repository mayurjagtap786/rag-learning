package com.example.rag.chunking;

import java.util.List;

public class FixedSizeChunkerTest {

    public static void main(String[] args) {
        FixedSizeChunker fixedSizeChunker = new FixedSizeChunker();

        String content = """
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                     Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                     Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                     Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                     Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                Product name is mandatory.
                Product price must be greater than zero.
                Product quantity cannot be negative.
                Product SKU must be unique.
                
                """;

        List<String> chunks = fixedSizeChunker.chunkDocument(content);

        System.out.println("Total Chunks: " + chunks.size());

        for (int i = 0; i < chunks.size(); i++) {

            System.out.println("Chunk Index: " + i);
            System.out.println(chunks.get(i));
        }
    }
}
