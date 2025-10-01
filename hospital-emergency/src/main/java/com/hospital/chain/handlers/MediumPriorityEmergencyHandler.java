package com.hospital.chain.handlers;

import com.hospital.chain.EmergencyHandler;
import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import java.util.logging.Logger;

/**
 * Handles medium-priority emergencies (priority level 3-4).
 * This handler processes emergencies that require prompt but not immediate response.
 * 
 * Design Pattern: Chain of Responsibility Pattern - Concrete Handler
 * 
 * Handles:
 * - Stroke (Priority 3)
 * - Respiratory Failure (Priority 4)
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class MediumPriorityEmergencyHandler extends EmergencyHandler {
    
    private static final Logger LOGGER = Logger.getLogger(MediumPriorityEmergencyHandler.class.getName());
    private static final int MEDIUM_PRIORITY_MIN = 3;
    private static final int MEDIUM_PRIORITY_MAX = 4;
    
    /**
     * Determines if this handler can process medium-priority emergencies
     * 
     * @param emergency The emergency to evaluate
     * @return true if emergency priority is 3 or 4
     */
    @Override
    protected boolean canHandle(Emergency emergency) {
        int priority = emergency.getType().getPriority();
        return priority >= MEDIUM_PRIORITY_MIN && priority <= MEDIUM_PRIORITY_MAX;
    }
    
    /**
     * Processes medium-priority emergencies with appropriate response protocols
     * 
     * @param emergency The emergency to process
     * @return true if emergency was successfully processed
     * @throws Exception if processing fails
     */
    @Override
    protected boolean processEmergency(Emergency emergency) throws Exception {
        LOGGER.info(String.format("⚠️ MEDIUM PRIORITY EMERGENCY HANDLER ACTIVATED for %s", 
                   emergency.getType().getDescription()));
        
        // Appropriate response for medium-priority emergencies
        switch (emergency.getType()) {
            case STROKE:
                handleStrokeProtocol(emergency);
                break;
            case RESPIRATORY_FAILURE:
                handleRespiratoryProtocol(emergency);
                break;
            default:
                LOGGER.warning("Unexpected emergency type in medium priority handler: " + 
                              emergency.getType());
                return false;
        }
        
        LOGGER.info("Medium priority emergency processing completed successfully");
        return true;
    }
    
    /**
     * Handles stroke emergencies with time-sensitive protocols
     */
    private void handleStrokeProtocol(Emergency emergency) {
        LOGGER.info("🧠 STROKE EMERGENCY - CODE STROKE ACTIVATED");
        LOGGER.info("- TIME-SENSITIVE RESPONSE REQUIRED");
        LOGGER.info("- Stroke team activated");
        LOGGER.info("- CT scan prepared for " + emergency.getLocation());
        LOGGER.info("- Neurologist alerted");
        LOGGER.info("- Thrombolytic therapy prepared");
        LOGGER.info("- Lab work expedited");
        LOGGER.info("- Response time target: < 5 minutes");
        
        // Simulate stroke response actions
        activateStrokeTeam(emergency.getLocation());
        prepareCTScan();
        prepareThrombolyticTherapy();
        alertSpecialists("Neurologist", "Radiologist");
    }
    
    /**
     * Handles respiratory failure emergencies
     */
    private void handleRespiratoryProtocol(Emergency emergency) {
        LOGGER.info("💨 RESPIRATORY FAILURE - RESPIRATORY CODE ACTIVATED");
        LOGGER.info("- URGENT RESPONSE REQUIRED");
        LOGGER.info("- Respiratory team dispatched");
        LOGGER.info("- Ventilator prepared at " + emergency.getLocation());
        LOGGER.info("- Oxygen therapy initiated");
        LOGGER.info("- Pulmonologist alerted");
        LOGGER.info("- Arterial blood gas analysis ordered");
        LOGGER.info("- Response time target: < 4 minutes");
        
        // Simulate respiratory response actions
        activateRespiratoryTeam(emergency.getLocation());
        prepareVentilator();
        initiateOxygenTherapy();
        alertSpecialists("Pulmonologist", "Respiratory Therapist");
    }
    
    /**
     * Activates stroke response team
     */
    private void activateStrokeTeam(String location) {
        LOGGER.info("🧠 Stroke team activated for " + location);
        LOGGER.info("Team includes: Neurologist, stroke nurse, CT technician");
    }
    
    /**
     * Prepares CT scan for stroke evaluation
     */
    private void prepareCTScan() {
        LOGGER.info("🔍 CT scan prepared - non-contrast head CT ready");
        LOGGER.info("Radiology technician standing by");
    }
    
    /**
     * Prepares thrombolytic therapy
     */
    private void prepareThrombolyticTherapy() {
        LOGGER.info("💉 Thrombolytic therapy prepared");
        LOGGER.info("tPA (tissue plasminogen activator) ready for administration");
    }
    
    /**
     * Activates respiratory response team
     */
    private void activateRespiratoryTeam(String location) {
        LOGGER.info("💨 Respiratory team activated for " + location);
        LOGGER.info("Team includes: Respiratory therapist, pulmonologist, ICU nurse");
    }
    
    /**
     * Prepares ventilator for respiratory support
     */
    private void prepareVentilator() {
        LOGGER.info("🫁 Mechanical ventilator prepared");
        LOGGER.info("Ventilator settings configured for emergency use");
    }
    
    /**
     * Initiates oxygen therapy
     */
    private void initiateOxygenTherapy() {
        LOGGER.info("💨 High-flow oxygen therapy initiated");
        LOGGER.info("Oxygen saturation monitoring activated");
    }
    
    /**
     * Alerts medical specialists
     */
    private void alertSpecialists(String... specialists) {
        for (String specialist : specialists) {
            LOGGER.info("📞 " + specialist + " alerted and responding");
        }
    }
    
    @Override
    public String getHandlerName() {
        return "Medium Priority Emergency Handler";
    }
}