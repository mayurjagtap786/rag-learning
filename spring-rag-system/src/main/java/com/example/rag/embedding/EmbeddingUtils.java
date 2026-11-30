package com.example.rag.embedding;

import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class EmbeddingUtils {

    public static byte[] toBytes(float[] vector){
        ByteBuffer buffer = ByteBuffer
                .allocate(vector.length * Float.BYTES)
                .order(ByteOrder.LITTLE_ENDIAN);

        for(float value : vector){
            buffer.putFloat(value);
        }
        return buffer.array();
    }

    public static float[] toFloat(byte[] bytes){
        if(bytes.length % Float.BYTES!=0){
            throw new IllegalArgumentException("Invalid embedding byte array");
        }
        ByteBuffer buffer = ByteBuffer
                .wrap(bytes)
                .order(ByteOrder.LITTLE_ENDIAN);
        float[] vector = new float[bytes.length / Float.BYTES];

        for(int i=0; i<vector.length; i++){
            vector[i]= buffer.getFloat();
        }
        return vector;
    }
}
