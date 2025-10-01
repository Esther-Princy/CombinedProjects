package com.hospital.model;

/**
 * Enumeration defining different types of hospital emergencies.
 * This enum supports extensibility by allowing new emergency types to be added easily.
 * 
 * Design Pattern: Part of the domain model supporting both Observer and Chain of Responsibility patterns
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public enum EmergencyType {
    CARDIAC_ARREST("Cardiac Arrest", 1),
    TRAUMA("Trauma/Accident", 2),
    STROKE("Stroke", 3),
    RESPIRATORY_FAILURE("Respiratory Failure", 4),
    FIRE("Fire Emergency", 5),
    SECURITY_BREACH("Security Breach", 6),
    SYSTEM_FAILURE("System Failure", 7);
    
    private final String description;
    private final int priority; // Lower number = higher priority
    
    /**
     * Constructor for EmergencyType enum
     * @param description Human-readable description of the emergency
     * @param priority Priority level (1 = highest priority)
     */
    EmergencyType(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }
    
    public String getDescription() {
        return description;
    }
    
    public int getPriority() {
        return priority;
    }
    
    @Override
    public String toString() {
        return String.format("%s (Priority: %d)", description, priority);
    }
}