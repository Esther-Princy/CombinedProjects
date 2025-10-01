package com.hospital.chain.handlers;

import com.hospital.chain.EmergencyHandler;
import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import java.util.logging.Logger;

/**
 * Handles high-priority emergencies (priority level 1-2).
 * This handler processes the most critical emergencies that require immediate response.
 * 
 * Design Pattern: Chain of Responsibility Pattern - Concrete Handler
 * 
 * Handles:
 * - Cardiac Arrest (Priority 1)
 * - Trauma/Accident (Priority 2)
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class HighPriorityEmergencyHandler extends EmergencyHandler {
    
    private static final Logger LOGGER = Logger.getLogger(HighPriorityEmergencyHandler.class.getName());
    private static final int HIGH_PRIORITY_THRESHOLD = 2;
    
    /**
     * Determines if this handler can process high-priority emergencies
     * 
     * @param emergency The emergency to evaluate
     * @return true if emergency priority is 1 or 2
     */
    @Override
    protected boolean canHandle(Emergency emergency) {
        return emergency.getType().getPriority() <= HIGH_PRIORITY_THRESHOLD;
    }
    
    /**
     * Processes high-priority emergencies with immediate response protocols
     * 
     * @param emergency The emergency to process
     * @return true if emergency was successfully processed
     * @throws Exception if processing fails
     */
    @Override
    protected boolean processEmergency(Emergency emergency) throws Exception {
        LOGGER.info(String.format("🚨 HIGH PRIORITY EMERGENCY HANDLER ACTIVATED for %s", 
                   emergency.getType().getDescription()));
        
        // Immediate response for high-priority emergencies
        switch (emergency.getType()) {
            case CARDIAC_ARREST:
                handleCardiacArrestProtocol(emergency);
                break;
            case TRAUMA:
                handleTraumaProtocol(emergency);
                break;
            default:
                LOGGER.warning("Unexpected emergency type in high priority handler: " + 
                              emergency.getType());
                return false;
        }
        
        LOGGER.info("High priority emergency processing completed successfully");
        return true;
    }
    
    /**
     * Handles cardiac arrest with immediate life-saving protocols
     */
    private void handleCardiacArrestProtocol(Emergency emergency) {
        LOGGER.info("⚡ CARDIAC ARREST - CODE BLUE ACTIVATED");
        LOGGER.info("- IMMEDIATE RESPONSE REQUIRED");
        LOGGER.info("- Activating hospital-wide code blue");
        LOGGER.info("- All available medical staff to " + emergency.getLocation());
        LOGGER.info("- Crash cart dispatched with defibrillator");
        LOGGER.info("- Anesthesiologist and cardiologist alerted");
        LOGGER.info("- OR prepared for emergency surgery");
        LOGGER.info("- Response time target: < 2 minutes");
        
        // Simulate immediate actions
        activateCodeBlue(emergency.getLocation());
        dispatchCrashCart(emergency.getLocation());
        alertSpecialists("Cardiologist", "Anesthesiologist");
    }
    
    /**
     * Handles trauma with rapid response protocols
     */
    private void handleTraumaProtocol(Emergency emergency) {
        LOGGER.info("🏥 TRAUMA EMERGENCY - CODE RED ACTIVATED");
        LOGGER.info("- RAPID RESPONSE REQUIRED");
        LOGGER.info("- Activating trauma team");
        LOGGER.info("- Trauma bay prepared at " + emergency.getLocation());
        LOGGER.info("- Blood bank alerted for potential transfusion");
        LOGGER.info("- Surgical team on standby");
        LOGGER.info("- Radiology prepared for emergency imaging");
        LOGGER.info("- Response time target: < 3 minutes");
        
        // Simulate immediate actions
        activateTraumaTeam(emergency.getLocation());
        prepareBloodBank();
        alertSpecialists("Trauma Surgeon", "Radiologist");
    }
    
    /**
     * Activates hospital-wide code blue
     */
    private void activateCodeBlue(String location) {
        LOGGER.info("📢 HOSPITAL ANNOUNCEMENT: CODE BLUE - " + location);
        LOGGER.info("All available medical personnel respond immediately");
    }
    
    /**
     * Dispatches crash cart to emergency location
     */
    private void dispatchCrashCart(String location) {
        LOGGER.info("🚑 Crash cart dispatched to " + location);
        LOGGER.info("Equipment: Defibrillator, medications, airway management");
    }
    
    /**
     * Activates trauma team
     */
    private void activateTraumaTeam(String location) {
        LOGGER.info("🏥 Trauma team activated for " + location);
        LOGGER.info("Team includes: Trauma surgeon, nurses, respiratory therapist");
    }
    
    /**
     * Prepares blood bank for potential transfusion
     */
    private void prepareBloodBank() {
        LOGGER.info("🩸 Blood bank prepared - Type O negative ready");
        LOGGER.info("Cross-matching initiated for patient");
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
        return "High Priority Emergency Handler";
    }
}