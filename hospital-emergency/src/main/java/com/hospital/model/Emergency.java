package com.hospital.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Represents an emergency event in the hospital system.
 * This class encapsulates all information about an emergency incident.
 * 
 * Design Pattern: Domain model used by both Observer and Chain of Responsibility patterns
 * 
 * Features:
 * - Immutable design for thread safety
 * - Unique identifier for tracking
 * - Timestamp for audit trail
 * - Comprehensive validation
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class Emergency {
    private final String id;
    private final EmergencyType type;
    private final String location;
    private final String description;
    private final LocalDateTime timestamp;
    private final String reportedBy;
    
    /**
     * Constructor for Emergency with validation
     * @param type Type of emergency (cannot be null)
     * @param location Location where emergency occurred (cannot be null or empty)
     * @param description Detailed description of the emergency (cannot be null or empty)
     * @param reportedBy Person or system reporting the emergency (cannot be null or empty)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Emergency(EmergencyType type, String location, String description, String reportedBy) {
        // Defensive programming: Validate all inputs
        this.type = Objects.requireNonNull(type, "Emergency type cannot be null");
        this.location = validateString(location, "Location");
        this.description = validateString(description, "Description");
        this.reportedBy = validateString(reportedBy, "Reported by");
        
        // Generate unique ID and timestamp
        this.id = UUID.randomUUID().toString();
        this.timestamp = LocalDateTime.now();
    }
    
    /**
     * Validates string parameters to ensure they are not null or empty
     * @param value String to validate
     * @param fieldName Name of the field for error messages
     * @return Trimmed string value
     * @throws IllegalArgumentException if string is null or empty
     */
    private String validateString(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
        return value.trim();
    }
    
    // Getters (no setters to maintain immutability)
    public String getId() { return id; }
    public EmergencyType getType() { return type; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getReportedBy() { return reportedBy; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Emergency emergency = (Emergency) obj;
        return Objects.equals(id, emergency.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Emergency{id='%s', type=%s, location='%s', timestamp=%s}", 
                           id, type, location, timestamp);
    }
}