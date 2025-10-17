package com.sharecare.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.gridfs.GridFSBucket;
import com.mongodb.client.gridfs.GridFSBuckets;

@Configuration
@EnableMongoAuditing
public class MongoConfig {
	   private static final String DATABASE_NAME = "sharecareapplication"; // Replace with your actual database name

	    @Bean
	    public GridFSBucket gridFSBucket(MongoClient mongoClient) {
	        MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);
	        return GridFSBuckets.create(database);
	    }
}
