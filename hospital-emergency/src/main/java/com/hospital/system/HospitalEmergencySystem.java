package com.hospital.system;

import com.hospital.chain.EmergencyHandler;
import com.hospital.chain.handlers.HighPriorityEmergencyHandler;
import com.hospital.chain.handlers.MediumPriorityEmergencyHandler;
import com.hospital.chain.handlers.LowPriorityEmergencyHandler;
import com.hospital.departments.ITDepartment;
import com.hospital.departments.MedicalDepartment;
import com.hospital.departments.SecurityDepartment;
import com.hospital.model.Emergency;
import com.hospital.observer.EmergencyNotificationCenter;
import com.hospital.observer.EmergencyObserver;
import java.util.logging.Logger;
import java.util.Objects;

/**
 * Main system class that integrates Observer and Chain of Responsibility patterns.
 * This class serves as the central coordinator for hospital emergency response.
 * 
 * Design Patterns Used:
 * 1. Observer Pattern - For notifying departments about emergencies
 * 2. Chain of Responsibility Pattern - For handling emergencies based on priority
 * 
 * Architecture Benefits:
 * - Loose coupling between components
 * - Easy extensibility for new departments and handlers
 * - Centralized emergency coordination
 * - Robust error handling and logging
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class HospitalEmergencySystem {
    
    private static final Logger LOGGER = Logger.getLogger(HospitalEmergencySystem.class.getName());
    
    // Observer Pattern components
    private final EmergencyNotificationCenter notificationCenter;
    
    // Chain of Responsibility Pattern components
    private final EmergencyHandler handlerChain;
    
    // System status
    private boolean systemActive;
    
    /**
     * Constructor initializes the hospital emergency system with all components
     */
    public HospitalEmergencySystem() {
        LOGGER.info("Initializing Hospital Emergency Response System...");
        
        // Initialize Observer Pattern components
        this.notificationCenter = new EmergencyNotificationCenter();
        initializeDepartments();
        
        // Initialize Chain of Responsibility Pattern components
        this.handlerChain = buildHandlerChain();
        
        this.systemActive = true;
        
        LOGGER.info("Hospital Emergency Response System initialized successfully");
        LOGGER.info(String.format("System Status: ACTIVE | Departments: %d | Handlers: 3", 
                   notificationCenter.getObserverCount()));
    }
    
    /**
     * Initializes and registers all hospital departments as observers
     */
    private void initializeDepartments() {
        LOGGER.info("Registering hospital departments...");
        
        // Register departments as observers
        registerDepartment(new MedicalDepartment());
        registerDepartment(new SecurityDepartment());
        registerDepartment(new ITDepartment());
        
        LOGGER.info("All departments registered successfully");
    }
    
    /**
     * Builds the chain of responsibility for emergency handling
     * 
     * @return The root handler of the chain
     */
    private EmergencyHandler buildHandlerChain() {
        LOGGER.info("Building emergency handler chain...");
        
        // Create handlers
        EmergencyHandler highPriorityHandler = new HighPriorityEmergencyHandler();
        EmergencyHandler mediumPriorityHandler = new MediumPriorityEmergencyHandler();
        EmergencyHandler lowPriorityHandler = new LowPriorityEmergencyHandler();
        
        // Build chain: High -> Medium -> Low
        highPriorityHandler.setNext(mediumPriorityHandler)
                          .setNext(lowPriorityHandler);
        
        LOGGER.info("Emergency handler chain built: High Priority -> Medium Priority -> Low Priority");
        return highPriorityHandler;
    }
    
    /**
     * Registers a department as an observer
     * 
     * @param department The department to register
     */
    public void registerDepartment(EmergencyObserver department) {
        Objects.requireNonNull(department, "Department cannot be null");
        notificationCenter.registerObserver(department);
        LOGGER.info(String.format("Department registered: %s", department.getObserverName()));
    }
    
    /**
     * Unregisters a department from receiving notifications
     * 
     * @param department The department to unregister
     * @return true if department was successfully unregistered
     */
    public boolean unregisterDepartment(EmergencyObserver department) {
        if (department == null) {
            LOGGER.warning("Cannot unregister null department");
            return false;
        }
        
        boolean result = notificationCenter.unregisterObserver(department);
        if (result) {
            LOGGER.info(String.format("Department unregistered: %s", department.getObserverName()));
        }
        return result;
    }
    
    /**
     * Reports an emergency to the system.
     * This method coordinates both notification (Observer) and handling (Chain of Responsibility).
     * 
     * @param emergency The emergency to report
     * @throws IllegalArgumentException if emergency is null
     * @throws IllegalStateException if system is not active
     */
    public void reportEmergency(Emergency emergency) {
        // Input validation
        Objects.requireNonNull(emergency, "Emergency cannot be null");
        
        if (!systemActive) {
            throw new IllegalStateException("Emergency system is not active");
        }
        
        LOGGER.info("=".repeat(80));
        LOGGER.info(String.format("🚨 EMERGENCY REPORTED: %s", emergency.getType().getDescription()));
        LOGGER.info(String.format("📍 Location: %s", emergency.getLocation()));
        LOGGER.info(String.format("📝 Description: %s", emergency.getDescription()));
        LOGGER.info(String.format("👤 Reported by: %s", emergency.getReportedBy()));
        LOGGER.info(String.format("🕐 Time: %s", emergency.getTimestamp()));
        LOGGER.info(String.format("⚡ Priority: %d", emergency.getType().getPriority()));
        LOGGER.info("=".repeat(80));
        
        try {
            // Phase 1: Notify all departments (Observer Pattern)
            LOGGER.info("Phase 1: Notifying all departments...");
            notificationCenter.notifyObservers(emergency);
            
            // Phase 2: Process emergency through handler chain (Chain of Responsibility Pattern)
            LOGGER.info("Phase 2: Processing emergency through handler chain...");
            boolean handled = handlerChain.handle(emergency);
            
            if (handled) {
                LOGGER.info("✅ Emergency successfully processed by handler chain");
            } else {
                LOGGER.warning("⚠️ No handler in chain could process this emergency type");
            }
            
            LOGGER.info("🏁 Emergency response completed");
            
        } catch (Exception e) {
            LOGGER.severe(String.format("❌ Error processing emergency %s: %s", 
                         emergency.getId(), e.getMessage()));
            throw new RuntimeException("Failed to process emergency", e);
        }
    }
    
    /**
     * Activates the emergency system
     */
    public void activateSystem() {
        this.systemActive = true;
        LOGGER.info("🟢 Hospital Emergency System ACTIVATED");
    }
    
    /**
     * Deactivates the emergency system
     */
    public void deactivateSystem() {
        this.systemActive = false;
        LOGGER.info("🔴 Hospital Emergency System DEACTIVATED");
    }
    
    /**
     * Checks if the system is currently active
     * 
     * @return true if system is active
     */
    public boolean isSystemActive() {
        return systemActive;
    }
    
    /**
     * Gets the number of registered departments
     * 
     * @return Number of registered departments
     */
    public int getRegisteredDepartmentCount() {
        return notificationCenter.getObserverCount();
    }
    
    /**
     * Gets system status information
     * 
     * @return System status string
     */
    public String getSystemStatus() {
        return String.format("System Status: %s | Departments: %d | Handlers: 3", 
                           systemActive ? "ACTIVE" : "INACTIVE", 
                           notificationCenter.getObserverCount());
    }
    
    /**
     * Performs system health check
     * 
     * @return true if all components are healthy
     */
    public boolean performHealthCheck() {
        LOGGER.info("Performing system health check...");
        
        boolean healthy = true;
        
        // Check if system is active
        if (!systemActive) {
            LOGGER.warning("System is not active");
            healthy = false;
        }
        
        // Check if departments are registered
        if (notificationCenter.getObserverCount() == 0) {
            LOGGER.warning("No departments registered");
            healthy = false;
        }
        
        // Check handler chain
        if (handlerChain == null) {
            LOGGER.warning("Handler chain is not initialized");
            healthy = false;
        }
        
        LOGGER.info(String.format("Health check completed: %s", healthy ? "HEALTHY" : "UNHEALTHY"));
        return healthy;
    }
}