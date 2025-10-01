package com.hospital.observer;

import com.hospital.model.Emergency;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Concrete implementation of EmergencySubject using Observer Pattern.
 * This class manages all emergency observers and handles notification distribution.
 * 
 * Design Pattern: Observer Pattern - Concrete Subject
 * 
 * Features:
 * - Thread-safe observer management using CopyOnWriteArrayList
 * - Comprehensive logging for audit trails
 * - Error handling to prevent one failed observer from affecting others
 * - Defensive programming with input validation
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class EmergencyNotificationCenter implements EmergencySubject {
    
    private static final Logger LOGGER = Logger.getLogger(EmergencyNotificationCenter.class.getName());
    
    // Thread-safe list for concurrent access
    private final List<EmergencyObserver> observers;
    
    /**
     * Constructor initializes the notification center with thread-safe observer list
     */
    public EmergencyNotificationCenter() {
        this.observers = new CopyOnWriteArrayList<>();
        LOGGER.info("Emergency Notification Center initialized");
    }
    
    /**
     * Registers an observer with validation and logging
     * 
     * @param observer The observer to register
     * @throws IllegalArgumentException if observer is null
     */
    @Override
    public void registerObserver(EmergencyObserver observer) {
        Objects.requireNonNull(observer, "Observer cannot be null");
        
        if (!observers.contains(observer)) {
            observers.add(observer);
            LOGGER.info(String.format("Observer registered: %s. Total observers: %d", 
                       observer.getObserverName(), observers.size()));
        } else {
            LOGGER.warning(String.format("Observer %s is already registered", 
                          observer.getObserverName()));
        }
    }
    
    /**
     * Unregisters an observer with logging
     * 
     * @param observer The observer to unregister
     * @return true if observer was successfully removed
     */
    @Override
    public boolean unregisterObserver(EmergencyObserver observer) {
        if (observer == null) {
            LOGGER.warning("Attempted to unregister null observer");
            return false;
        }
        
        boolean removed = observers.remove(observer);
        if (removed) {
            LOGGER.info(String.format("Observer unregistered: %s. Total observers: %d", 
                       observer.getObserverName(), observers.size()));
        } else {
            LOGGER.warning(String.format("Observer %s was not found for removal", 
                          observer.getObserverName()));
        }
        return removed;
    }
    
    /**
     * Notifies all active observers about an emergency.
     * Uses defensive programming to ensure one failed observer doesn't affect others.
     * 
     * @param emergency The emergency to notify observers about
     */
    @Override
    public void notifyObservers(Emergency emergency) {
        Objects.requireNonNull(emergency, "Emergency cannot be null");
        
        LOGGER.info(String.format("Notifying %d observers about emergency: %s", 
                   observers.size(), emergency.getId()));
        
        List<String> failedObservers = new ArrayList<>();
        int successfulNotifications = 0;
        
        for (EmergencyObserver observer : observers) {
            try {
                // Only notify active observers
                if (observer.isActive()) {
                    observer.onEmergencyReported(emergency);
                    successfulNotifications++;
                    LOGGER.fine(String.format("Successfully notified observer: %s", 
                               observer.getObserverName()));
                } else {
                    LOGGER.info(String.format("Skipping inactive observer: %s", 
                               observer.getObserverName()));
                }
            } catch (Exception e) {
                // Log error but continue with other observers
                String observerName = observer.getObserverName();
                failedObservers.add(observerName);
                LOGGER.log(Level.SEVERE, 
                          String.format("Failed to notify observer %s: %s", 
                                      observerName, e.getMessage()), e);
            }
        }
        
        // Log summary of notification results
        LOGGER.info(String.format("Emergency notification complete. Success: %d, Failed: %d", 
                   successfulNotifications, failedObservers.size()));
        
        if (!failedObservers.isEmpty()) {
            LOGGER.warning("Failed observers: " + String.join(", ", failedObservers));
        }
    }
    
    /**
     * Returns the current number of registered observers
     * 
     * @return Number of registered observers
     */
    @Override
    public int getObserverCount() {
        return observers.size();
    }
    
    /**
     * Gets a copy of all registered observers for inspection
     * 
     * @return List of all registered observers
     */
    public List<EmergencyObserver> getAllObservers() {
        return new ArrayList<>(observers);
    }
}