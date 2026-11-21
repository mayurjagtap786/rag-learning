
package com.example.rag.service;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class VectorUtils {

    private VectorUtils() {}

    public static double cosineSimilarity(
            float[] a,
            float[] b) {

        if (a == null || b == null || a.length == 0
                || a.length != b.length) {
            throw new IllegalArgumentException(
                    "Invalid vector dimensions"
            );
        }

        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;

        for (int i = 0; i < a.length; i++) {

            dotProduct += (double) a[i] * b[i];

            normA += (double) a[i] * a[i];

            normB += (double) b[i] * b[i];
        }

        if (normA == 0 || normB == 0) {
            return 0.0;
        }

        return dotProduct /
                (Math.sqrt(normA) * Math.sqrt(normB));
    }

    public static byte[] toBlob(float[] vector) {

        ByteBuffer buffer = ByteBuffer
                .allocate(vector.length * Float.BYTES)
                .order(ByteOrder.LITTLE_ENDIAN);

        for (float value : vector) {
            buffer.putFloat(value);
        }

        return buffer.array();
    }

    public static float[] fromBlob(byte[] blob) {

        if (blob == null ||
                blob.length == 0 ||
                blob.length % Float.BYTES != 0) {

            throw new IllegalArgumentException(
                    "Invalid embedding BLOB"
            );
        }

        ByteBuffer buffer = ByteBuffer
                .wrap(blob)
                .order(ByteOrder.LITTLE_ENDIAN);

        float[] vector = new float[
                blob.length / Float.BYTES
        ];

        for (int i = 0; i < vector.length; i++) {
            vector[i] = buffer.getFloat();
        }

        return vector;
    }
}
