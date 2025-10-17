package com.sharecare.utils;
import java.util.Base64;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public class Base64CompressionUtil {

    // Compress Base64 string
    public static String compressBase64(String data) {
        try {
            byte[] input = Base64.getDecoder().decode(data);
            Deflater deflater = new Deflater();
            deflater.setInput(input);
            deflater.finish();
            
            byte[] buffer = new byte[input.length];
            int compressedDataLength = deflater.deflate(buffer);
            
            byte[] compressedBytes = new byte[compressedDataLength];
            System.arraycopy(buffer, 0, compressedBytes, 0, compressedDataLength);
            
            return Base64.getEncoder().encodeToString(compressedBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return data; // Fallback to original data if compression fails
        }
    }

    // Decompress Base64 string
    public static String decompressBase64(String data) {
        try {
            byte[] compressedData = Base64.getDecoder().decode(data);
            Inflater inflater = new Inflater();
            inflater.setInput(compressedData);
            
            byte[] buffer = new byte[compressedData.length * 2]; // Allocate a larger buffer
            int decompressedDataLength = inflater.inflate(buffer);
            
            byte[] decompressedBytes = new byte[decompressedDataLength];
            System.arraycopy(buffer, 0, decompressedBytes, 0, decompressedDataLength);
            
            return Base64.getEncoder().encodeToString(decompressedBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return data; // Fallback to original data if decompression fails
        }
    }
}
