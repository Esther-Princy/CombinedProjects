package com.hospital.chain.handlers;

import com.hospital.chain.EmergencyHandler;
import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import java.util.logging.Logger;

/**
 * Handles low-priority emergencies (priority level 5+).
 * This handler processes emergencies that require response but are not immediately life-threatening.
 * 
 * Design Pattern: Chain of Responsibility Pattern - Concrete Handler
 * 
 * Handles:
 * - Fire Emergency (Priority 5)
 * - Security Breach (Priority 6)
 * - System Failure (Priority 7)
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class LowPriorityEmergencyHandler extends EmergencyHandler {
    
    private static final Logger LOGGER = Logger.getLogger(LowPriorityEmergencyHandler.class.getName());
    private static final int LOW_PRIORITY_THRESHOLD = 5;
    
    /**
     * Determines if this handler can process low-priority emergencies
     * 
     * @param emergency The emergency to evaluate
     * @return true if emergency priority is 5 or higher
     */
    @Override
    protected boolean canHandle(Emergency emergency) {
        return emergency.getType().getPriority() >= LOW_PRIORITY_THRESHOLD;
    }
    
    /**
     * Processes low-priority emergencies with systematic response protocols
     * 
     * @param emergency The emergency to process
     * @return true if emergency was successfully processed
     * @throws Exception if processing fails
     */
    @Override
    protected boolean processEmergency(Emergency emergency) throws Exception {
        LOGGER.info(String.format("📋 LOW PRIORITY EMERGENCY HANDLER ACTIVATED for %s", 
                   emergency.getType().getDescription()));
        
        // Systematic response for low-priority emergencies
        switch (emergency.getType()) {
            case FIRE:
                handleFireProtocol(emergency);
                break;
            case SECURITY_BREACH:
                handleSecurityProtocol(emergency);
                break;
            case SYSTEM_FAILURE:
                handleSystemFailureProtocol(emergency);
                break;
            default:
                LOGGER.warning("Unexpected emergency type in low priority handler: " + 
                              emergency.getType());
                return false;
        }
        
        LOGGER.info("Low priority emergency processing completed successfully");
        return true;
    }
    
    /**
     * Handles fire emergencies with evacuation and safety protocols
     */
    private void handleFireProtocol(Emergency emergency) {
        LOGGER.info("🔥 FIRE EMERGENCY - EVACUATION PROTOCOL ACTIVATED");
        LOGGER.info("- SYSTEMATIC EVACUATION REQUIRED");
        LOGGER.info("- Fire department contacted");
        LOGGER.info("- Evacuation procedures initiated at " + emergency.getLocation());
        LOGGER.info("- Fire suppression systems activated");
        LOGGER.info("- Patient evacuation coordinated");
        LOGGER.info("- Emergency exits secured");
        LOGGER.info("- Response time target: < 10 minutes");
        
        // Simulate fire response actions
        contactFireDepartment();
        activateFireSuppression(emergency.getLocation());
        coordinateEvacuation(emergency.getLocation());
        secureEmergencyExits();
    }
    
    /**
     * Handles security breach emergencies
     */
    private void handleSecurityProtocol(Emergency emergency) {
        LOGGER.info("🔒 SECURITY BREACH - SECURITY PROTOCOL ACTIVATED");
        LOGGER.info("- CONTAINMENT PROCEDURES INITIATED");
        LOGGER.info("- Security team dispatched to " + emergency.getLocation());
        LOGGER.info("- Access control systems activated");
        LOGGER.info("- Surveillance systems reviewed");
        LOGGER.info("- Law enforcement contacted if necessary");
        LOGGER.info("- Sensitive areas secured");
        LOGGER.info("- Response time target: < 8 minutes");
        
        // Simulate security response actions
        dispatchSecurityTeam(emergency.getLocation());
        activateAccessControl();
        reviewSurveillance();
        secureAreas();
    }
    
    /**
     * Handles system failure emergencies
     */
    private void handleSystemFailureProtocol(Emergency emergency) {
        LOGGER.info("💻 SYSTEM FAILURE - IT RECOVERY PROTOCOL ACTIVATED");
        LOGGER.info("- SYSTEM RECOVERY PROCEDURES INITIATED");
        LOGGER.info("- IT team dispatched to " + emergency.getLocation());
        LOGGER.info("- Backup systems activated");
        LOGGER.info("- System diagnostics initiated");
        LOGGER.info("- Critical systems prioritized");
        LOGGER.info("- User notifications sent");
        LOGGER.info("- Response time target: < 15 minutes");
        
        // Simulate IT response actions
        dispatchITTeam(emergency.getLocation());
        activateBackupSystems();
        runSystemDiagnostics();
        prioritizeCriticalSystems();
    }
    
    /**
     * Contacts fire department
     */
    private void contactFireDepartment() {
        LOGGER.info("🚒 Fire department contacted - ETA 5 minutes");
        LOGGER.info("Fire trucks and emergency personnel dispatched");
    }
    
    /**
     * Activates fire suppression systems
     */
    private void activateFireSuppression(String location) {
        LOGGER.info("🔥 Fire suppression systems activated at " + location);
        LOGGER.info("Sprinkler systems and fire extinguishers ready");
    }
    
    /**
     * Coordinates evacuation procedures
     */
    private void coordinateEvacuation(String location) {
        LOGGER.info("🚶 Evacuation procedures coordinated for " + location);
        LOGGER.info("Patient transport teams mobilized");
        LOGGER.info("Evacuation routes cleared");
    }
    
    /**
     * Secures emergency exits
     */
    private void secureEmergencyExits() {
        LOGGER.info("🚪 Emergency exits secured and monitored");
        LOGGER.info("Exit routes clearly marked and accessible");
    }
    
    /**
     * Dispatches security team
     */
    private void dispatchSecurityTeam(String location) {
        LOGGER.info("🔒 Security team dispatched to " + location);
        LOGGER.info("Armed and trained security personnel responding");
    }
    
    /**
     * Activates access control systems
     */
    private void activateAccessControl() {
        LOGGER.info("🔐 Access control systems activated");
        LOGGER.info("Restricted areas locked down");
    }
    
    /**
     * Reviews surveillance footage
     */
    private void reviewSurveillance() {
        LOGGER.info("📹 Surveillance systems reviewed");
        LOGGER.info("Security footage analyzed for threats");
    }
    
    /**
     * Secures sensitive areas
     */
    private void secureAreas() {
        LOGGER.info("🏥 Sensitive areas secured");
        LOGGER.info("Patient records and medical equipment protected");
    }
    
    /**
     * Dispatches IT team
     */
    private void dispatchITTeam(String location) {
        LOGGER.info("💻 IT team dispatched to " + location);
        LOGGER.info("Technical specialists and equipment ready");
    }
    
    /**
     * Activates backup systems
     */
    private void activateBackupSystems() {
        LOGGER.info("🔄 Backup systems activated");
        LOGGER.info("Redundant systems online and operational");
    }
    
    /**
     * Runs system diagnostics
     */
    private void runSystemDiagnostics() {
        LOGGER.info("🔍 System diagnostics initiated");
        LOGGER.info("Hardware and software systems analyzed");
    }
    
    /**
     * Prioritizes critical systems
     */
    private void prioritizeCriticalSystems() {
        LOGGER.info("⚡ Critical systems prioritized");
        LOGGER.info("Life support and patient monitoring systems secured");
    }
    
    @Override
    public String getHandlerName() {
        return "Low Priority Emergency Handler";
    }
}