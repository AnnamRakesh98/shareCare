package com.sharecare.services;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.sharecare.entity.CountersForUserId;

@Service
public class UserIdGeneratorService {

    @Autowired
    private MongoOperations mongoOperations;

    public String generateUserId() {
        // Get the current Month and Year (MMYY)
        String datePrefix = new SimpleDateFormat("MMyy").format(new Date());

        // Query the counter for the current MMYY
        Query query = new Query(Criteria.where("_id").is(datePrefix));

        // Increment sequence value
        Update update = new Update().inc("sequenceValue", 1);

        // Find and update the counter, creating it if not exists
        CountersForUserId counter = mongoOperations.findAndModify(
                query,
                update,
                FindAndModifyOptions.options().returnNew(true).upsert(true),
                CountersForUserId.class
        );

        // Ensure sequence number is 6 digits
        int sequence = counter.getSequenceValue();
        String sequenceFormatted = String.format("%06d", sequence);

        // Construct user ID
        return "SC-" + datePrefix + "-" + sequenceFormatted;
}
}