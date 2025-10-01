package com.hospital.departments;

import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import com.hospital.observer.EmergencyObserver;
import java.util.logging.Logger;
import java.util.Set;
import java.util.EnumSet;

/**
 * IT Department implementation of EmergencyObserver.
 * Handles system failures and maintains critical hospital IT infrastructure.
 * 
 * Design Pattern: Observer Pattern - Concrete Observer
 * 
 * Responsibilities:
 * - Monitor for system failures and IT emergencies
 * - Maintain critical hospital systems
 * - Ensure data backup and recovery
 * - Support other departments' IT needs during emergencies
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class ITDepartment implements EmergencyObserver {
    
    private static final Logger LOGGER = Logger.getLogger(ITDepartment.class.getName());
    
    private final String departmentName;
    private boolean isActive;
    private final Set<EmergencyType> handledEmergencies;
    
    /**
     * Constructor initializes the IT department
     */
    public ITDepartment() {
        this.departmentName = "IT Department";
        this.isActive = true;
        
        // Define which emergency types this department handles
        this.handledEmergencies = EnumSet.of(
            EmergencyType.SYSTEM_FAILURE
        );
        
        LOGGER.info("IT Department initialized and monitoring system health");
    }
    
    /**
     * Handles emergency notifications for IT-related emergencies
     * 
     * @param emergency The emergency that has been reported
     * @throws Exception if unable to respond to emergency
     */
    @Override
    public void onEmergencyReported(Emergency emergency) throws Exception {
        if (!isActive) {
            LOGGER.warning("IT Department is inactive, cannot respond to emergency");
            return;
        }
        
        if (!handledEmergencies.contains(emergency.getType())) {
            // IT department provides support for all emergencies
            LOGGER.info(String.format("IT Department providing support for %s at %s", 
                       emergency.getType().getDescription(), emergency.getLocation()));
            provideTechnicalSupport(emergency);
            return;
        }
        
        LOGGER.info(String.format("💻 IT ALERT: Responding to %s at %s", 
                   emergency.getType().getDescription(), emergency.getLocation()));
        
        // Handle specific IT emergencies
        switch (emergency.getType()) {
            case SYSTEM_FAILURE:
                handleSystemFailure(emergency);
                break;
            default:
                LOGGER.warning("Unhandled IT emergency type: " + emergency.getType());
        }
    }
    
    /**
     * Handles system failure emergencies
     */
    private void handleSystemFailure(Emergency emergency) {
        LOGGER.info("⚠️ SYSTEM FAILURE PROTOCOL ACTIVATED");
        LOGGER.info("- Assessing system failure at " + emergency.getLocation());
        LOGGER.info("- Activating backup systems");
        LOGGER.info("- Initiating disaster recovery procedures");
        LOGGER.info("- Dispatching technical team");
        LOGGER.info("- Ensuring critical systems remain operational");
        LOGGER.info("- Estimated restoration time: 15 minutes");
        
        // Simulate system recovery steps
        performSystemDiagnostics();
        activateBackupSystems();
        notifyAffectedDepartments();
    }
    
    /**
     * Provides technical support for other emergency types
     */
    private void provideTechnicalSupport(Emergency emergency) {
        LOGGER.info("🔧 IT SUPPORT: Providing technical assistance");
        LOGGER.info("- Ensuring communication systems are operational");
        LOGGER.info("- Monitoring network performance");
        LOGGER.info("- Ready to assist with technical needs");
    }
    
    /**
     * Performs system diagnostics
     */
    private void performSystemDiagnostics() {
        LOGGER.info("Running comprehensive system diagnostics...");
        LOGGER.info("- Checking server health: OK");
        LOGGER.info("- Verifying network connectivity: OK");
        LOGGER.info("- Testing database connections: OK");
        LOGGER.info("- Monitoring application performance: OK");
    }
    
    /**
     * Activates backup systems
     */
    private void activateBackupSystems() {
        LOGGER.info("Activating backup systems...");
        LOGGER.info("- Failover to backup servers: COMPLETE");
        LOGGER.info("- Switching to redundant network paths: COMPLETE");
        LOGGER.info("- Backup power systems: ONLINE");
        LOGGER.info("- Data replication: VERIFIED");
    }
    
    /**
     * Notifies affected departments about system status
     */
    private void notifyAffectedDepartments() {
        LOGGER.info("Notifying affected departments...");
        LOGGER.info("- Medical systems: OPERATIONAL");
        LOGGER.info("- Patient records: ACCESSIBLE");
        LOGGER.info("- Communication systems: RESTORED");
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
        LOGGER.info(String.format("IT Department status changed to: %s", 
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
}