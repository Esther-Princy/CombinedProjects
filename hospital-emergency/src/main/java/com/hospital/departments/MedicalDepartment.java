package com.hospital.departments;

import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import com.hospital.observer.EmergencyObserver;
import java.util.logging.Logger;
import java.util.Set;
import java.util.EnumSet;

/**
 * Medical Department implementation of EmergencyObserver.
 * Handles medical emergencies and coordinates medical response.
 * 
 * Design Pattern: Observer Pattern - Concrete Observer
 * 
 * Responsibilities:
 * - Monitor for medical emergencies
 * - Coordinate medical response teams
 * - Manage medical equipment and resources
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class MedicalDepartment implements EmergencyObserver {
    
    private static final Logger LOGGER = Logger.getLogger(MedicalDepartment.class.getName());
    
    private final String departmentName;
    private boolean isActive;
    private final Set<EmergencyType> handledEmergencies;
    
    /**
     * Constructor initializes the medical department
     */
    public MedicalDepartment() {
        this.departmentName = "Medical Department";
        this.isActive = true;
        
        // Define which emergency types this department handles
        this.handledEmergencies = EnumSet.of(
            EmergencyType.CARDIAC_ARREST,
            EmergencyType.TRAUMA,
            EmergencyType.STROKE,
            EmergencyType.RESPIRATORY_FAILURE
        );
        
        LOGGER.info("Medical Department initialized and ready for emergencies");
    }
    
    /**
     * Handles emergency notifications for medical emergencies
     * 
     * @param emergency The emergency that has been reported
     * @throws Exception if unable to respond to emergency
     */
    @Override
    public void onEmergencyReported(Emergency emergency) throws Exception {
        if (!isActive) {
            LOGGER.warning("Medical Department is inactive, cannot respond to emergency");
            return;
        }
        
        if (!handledEmergencies.contains(emergency.getType())) {
            LOGGER.info(String.format("Emergency type %s not handled by Medical Department", 
                       emergency.getType()));
            return;
        }
        
        LOGGER.info(String.format("MEDICAL ALERT: Responding to %s at %s", 
                   emergency.getType().getDescription(), emergency.getLocation()));
        
        // Simulate medical response based on emergency type
        switch (emergency.getType()) {
            case CARDIAC_ARREST:
                handleCardiacArrest(emergency);
                break;
            case TRAUMA:
                handleTrauma(emergency);
                break;
            case STROKE:
                handleStroke(emergency);
                break;
            case RESPIRATORY_FAILURE:
                handleRespiratoryFailure(emergency);
                break;
            default:
                LOGGER.warning("Unhandled medical emergency type: " + emergency.getType());
        }
    }
    
    /**
     * Handles cardiac arrest emergencies
     */
    private void handleCardiacArrest(Emergency emergency) {
        LOGGER.info("🚨 CARDIAC ARREST PROTOCOL ACTIVATED");
        LOGGER.info("- Dispatching crash cart to " + emergency.getLocation());
        LOGGER.info("- Alerting cardiologist on call");
        LOGGER.info("- Preparing defibrillator and emergency medications");
        LOGGER.info("- ETA: 2 minutes");
    }
    
    /**
     * Handles trauma emergencies
     */
    private void handleTrauma(Emergency emergency) {
        LOGGER.info("🏥 TRAUMA PROTOCOL ACTIVATED");
        LOGGER.info("- Activating trauma team for " + emergency.getLocation());
        LOGGER.info("- Preparing OR and blood bank");
        LOGGER.info("- Dispatching mobile trauma unit");
        LOGGER.info("- ETA: 3 minutes");
    }
    
    /**
     * Handles stroke emergencies
     */
    private void handleStroke(Emergency emergency) {
        LOGGER.info("🧠 STROKE PROTOCOL ACTIVATED");
        LOGGER.info("- Activating stroke team for " + emergency.getLocation());
        LOGGER.info("- Preparing CT scan and thrombolytic therapy");
        LOGGER.info("- Alerting neurologist");
        LOGGER.info("- ETA: 4 minutes");
    }
    
    /**
     * Handles respiratory failure emergencies
     */
    private void handleRespiratoryFailure(Emergency emergency) {
        LOGGER.info("💨 RESPIRATORY EMERGENCY PROTOCOL ACTIVATED");
        LOGGER.info("- Dispatching respiratory team to " + emergency.getLocation());
        LOGGER.info("- Preparing ventilator and oxygen therapy");
        LOGGER.info("- Alerting pulmonologist");
        LOGGER.info("- ETA: 3 minutes");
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
        LOGGER.info(String.format("Medical Department status changed to: %s", 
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