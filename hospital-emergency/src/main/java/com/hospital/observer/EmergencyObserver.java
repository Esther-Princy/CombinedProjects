package com.hospital.observer;

import com.hospital.model.Emergency;

/**
 * Observer interface for the Observer Pattern implementation.
 * All departments and systems that need to be notified of emergencies must implement this interface.
 * 
 * Design Pattern: Observer Pattern - Observer interface
 * 
 * Benefits:
 * - Loose coupling between emergency notification system and departments
 * - Easy to add new departments without modifying existing code
 * - Supports multiple observers for the same emergency
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public interface EmergencyObserver {
    
    /**
     * Called when an emergency is reported to the system.
     * Each observer (department) should implement their specific response logic.
     * 
     * @param emergency The emergency that has been reported
     * @throws Exception if the observer cannot handle the emergency notification
     */
    void onEmergencyReported(Emergency emergency) throws Exception;
    
    /**
     * Returns the name/identifier of this observer.
     * Used for logging and identification purposes.
     * 
     * @return String identifier for this observer
     */
    String getObserverName();
    
    /**
     * Indicates whether this observer is currently active and able to respond.
     * Inactive observers will not receive notifications.
     * 
     * @return true if observer is active, false otherwise
     */
    default boolean isActive() {
        return true;
    }
}