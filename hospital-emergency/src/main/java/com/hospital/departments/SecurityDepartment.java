package com.hospital.departments;

import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import com.hospital.observer.EmergencyObserver;
import java.util.logging.Logger;
import java.util.Set;
import java.util.EnumSet;

/**
 * Security Department implementation of EmergencyObserver.
 * Handles security-related emergencies and coordinates security response.
 * 
 * Design Pattern: Observer Pattern - Concrete Observer
 * 
 * Responsibilities:
 * - Monitor for security breaches and threats
 * - Coordinate security response teams
 * - Manage access control during emergencies
 * - Interface with law enforcement when needed
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class SecurityDepartment implements EmergencyObserver {
    
    private static final Logger LOGGER = Logger.getLogger(SecurityDepartment.class.getName());
    
    private final String departmentName;
    private boolean isActive;
    private final Set<EmergencyType> handledEmergencies;
    
    /**
     * Constructor initializes the security department
     */
    public SecurityDepartment() {
        this.departmentName = "Security Department";
        this.isActive = true;
        
        // Define which emergency types this department handles
        this.handledEmergencies = EnumSet.of(
            EmergencyType.SECURITY_BREACH,
            EmergencyType.FIRE // Security also responds to fires for evacuation
        );
        
        LOGGER.info("Security Department initialized and monitoring for threats");
    }
    
    /**
     * Handles emergency notifications for security-related emergencies
     * 
     * @param emergency The emergency that has been reported
     * @throws Exception if unable to respond to emergency
     */
    @Override
    public void onEmergencyReported(Emergency emergency) throws Exception {
        if (!isActive) {
            LOGGER.warning("Security Department is inactive, cannot respond to emergency");
            return;
        }
        
        if (!handledEmergencies.contains(emergency.getType())) {
            // Security department monitors all emergencies for situational awareness
            LOGGER.info(String.format("Security Department aware of %s at %s - monitoring situation", 
                       emergency.getType().getDescription(), emergency.getLocation()));
            return;
        }
        
        LOGGER.info(String.format("🔒 SECURITY ALERT: Responding to %s at %s", 
                   emergency.getType().getDescription(), emergency.getLocation()));
        
        // Handle specific security emergencies
        switch (emergency.getType()) {
            case SECURITY_BREACH:
                handleSecurityBreach(emergency);
                break;
            case FIRE:
                handleFireEvacuation(emergency);
                break;
            default:
                LOGGER.warning("Unhandled security emergency type: " + emergency.getType());
        }
    }
    
    /**
     * Handles security breach emergencies
     */
    private void handleSecurityBreach(Emergency emergency) {
        LOGGER.info("🚨 SECURITY BREACH PROTOCOL ACTIVATED");
        LOGGER.info("- Dispatching security team to " + emergency.getLocation());
        LOGGER.info("- Initiating lockdown procedures");
        LOGGER.info("- Reviewing security camera footage");
        LOGGER.info("- Alerting law enforcement if necessary");
        LOGGER.info("- Securing sensitive areas and patient information");
        LOGGER.info("- ETA: 1 minute");
    }
    
    /**
     * Handles fire evacuation procedures
     */
    private void handleFireEvacuation(Emergency emergency) {
        LOGGER.info("🔥 FIRE EVACUATION PROTOCOL ACTIVATED");
        LOGGER.info("- Coordinating evacuation of " + emergency.getLocation());
        LOGGER.info("- Securing exit routes and emergency exits");
        LOGGER.info("- Assisting with patient evacuation");
        LOGGER.info("- Establishing perimeter control");
        LOGGER.info("- Coordinating with fire department");
        LOGGER.info("- ETA: 30 seconds");
    }
    
    @Override
    public String getObserverName() {
        return departmentName;
    }
    
    @Override
    public boolean isActive() {
        return isActive;
    }
    
    /**
     * Sets the active status of the department
     * 
     * @param active true to activate, false to deactivate
     */
    public void setActive(boolean active) {
        this.isActive = active;
        LOGGER.info(String.format("Security Department status changed to: %s", 
                   active ? "ACTIVE" : "INACTIVE"));
    }
    
    /**
     * Gets the set of emergency types handled by this department
     * 
     * @return Set of handled emergency types
     */
    public Set<EmergencyType> getHandledEmergencies() {
        return EnumSet.copyOf(handledEmergencies);
    }
    
    /**
     * Initiates hospital-wide lockdown
     */
    public void initiateLockdown() {
        LOGGER.info("🔒 HOSPITAL LOCKDOWN INITIATED");
        LOGGER.info("- All entrances secured");
        LOGGER.info("- Access control systems activated");
        LOGGER.info("- Staff and visitor movement restricted");
    }
}