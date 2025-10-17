package com.sharecare.entity.enumclass;

public enum Gender {
    MALE,
    FEMALE,
    OTHER;

    public static Gender fromString(String value) {
        switch (value.toUpperCase()) {
            case "MALE":
                return MALE;
            case "FEMALE":
                return FEMALE;
            case "OTHER":
                return OTHER;
            default:
                throw new IllegalArgumentException("Unknown gender: " + value);
        }
    }
}
