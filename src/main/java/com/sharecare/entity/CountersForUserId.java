package com.sharecare.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "counters_For_UserId")
public class CountersForUserId {
    @Id
    private String id; // Format: MMYY (like "0225" for Feb 2025)
    private int sequenceValue;

    public CountersForUserId() {}

    public CountersForUserId(String id, int sequenceValue) {
        this.id = id;
        this.sequenceValue = sequenceValue;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getSequenceValue() {
        return sequenceValue;
    }

    public void setSequenceValue(int sequenceValue) {
        this.sequenceValue = sequenceValue;
    }
}