package com.hospital.observer;

import com.hospital.model.Emergency;

/**
 * Subject interface for the Observer Pattern implementation.
 * Defines the contract for managing observers and notifying them of emergencies.
 * 
 * Design Pattern: Observer Pattern - Subject interface
 * 
 * This interface allows for different implementations of the notification system
 * while maintaining a consistent API for observer management.
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public interface EmergencySubject {
    
    /**
     * Registers an observer to receive emergency notifications.
     * 
     * @param observer The observer to register
     * @throws IllegalArgumentException if observer is null
     */
    void registerObserver(EmergencyObserver observer);
    
    /**
     * Unregisters an observer from receiving emergency notifications.
     * 
     * @param observer The observer to unregister
     * @return true if observer was successfully removed, false if not found
     */
    boolean unregisterObserver(EmergencyObserver observer);
    
    /**
     * Notifies all registered observers about an emergency.
     * 
     * @param emergency The emergency to notify observers about
     */
    void notifyObservers(Emergency emergency);
    
    /**
     * Returns the number of currently registered observers.
     * 
     * @return Number of registered observers
     */
    int getObserverCount();
}