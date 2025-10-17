package com.sharecare.services;

import com.mongodb.client.gridfs.GridFSBucket;
import com.mongodb.client.gridfs.model.GridFSUploadOptions;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Base64;

@Service
public class GridFSService {

    @Autowired
    private GridFsTemplate gridFsTemplate;

    @Autowired
    private GridFSBucket gridFSBucket;

    // 🔹 Store Base64 as a file in GridFS
    public String storeBase64File(String base64String, String filename, String contentType) {
        try {
            byte[] fileBytes = Base64.getDecoder().decode(base64String); // Decode Base64 to bytes
            ByteArrayInputStream inputStream = new ByteArrayInputStream(fileBytes);

            GridFSUploadOptions options = new GridFSUploadOptions().metadata(null); // Optional metadata
            ObjectId fileId = gridFsTemplate.store(inputStream, filename, contentType, options);

            return fileId.toHexString(); // Return the stored file ID
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid Base64 format", e);
        }
    }

    // 🔹 Retrieve file from GridFS and convert it back to Base64
    public String retrieveFileAsBase64(String fileId) {
        try {
            byte[] fileBytes = gridFsTemplate.getResource(fileId).getInputStream().readAllBytes();
            return Base64.getEncoder().encodeToString(fileBytes); // Convert bytes back to Base64
        } catch (IOException e) {
            return null; // Handle missing files gracefully
        }
    }

    // 🔹 Delete a file from GridFS
    public boolean deleteFile(String fileId) {
        try {
            gridFsTemplate.delete(new org.springframework.data.mongodb.core.query.Query(
                    org.springframework.data.mongodb.core.query.Criteria.where("_id").is(fileId)));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

