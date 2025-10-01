package com.hospital.chain;

import com.hospital.model.Emergency;

/**
 * Abstract base class for Chain of Responsibility Pattern implementation.
 * Defines the structure for handling emergency requests in a chain.
 * 
 * Design Pattern: Chain of Responsibility Pattern - Handler interface
 * 
 * Benefits:
 * - Decouples sender from receiver
 * - Allows dynamic chain configuration
 * - Easy to add new handlers without modifying existing code
 * - Supports different handling strategies
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public abstract class EmergencyHandler {
    
    protected EmergencyHandler nextHandler;
    
    /**
     * Sets the next handler in the chain
     * 
     * @param nextHandler The next handler to process the request if this handler cannot
     * @return The next handler for method chaining
     */
    public EmergencyHandler setNext(EmergencyHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }
    
    /**
     * Handles the emergency request. This method implements the chain logic.
     * Subclasses should override canHandle() and processEmergency() methods.
     * 
     * @param emergency The emergency to handle
     * @return true if emergency was handled, false otherwise
     */
    public final boolean handle(Emergency emergency) {
        if (emergency == null) {
            throw new IllegalArgumentException("Emergency cannot be null");
        }
        
        try {
            // Check if this handler can process the emergency
            if (canHandle(emergency)) {
                return processEmergency(emergency);
            }
            
            // Pass to next handler in chain
            if (nextHandler != null) {
                return nextHandler.handle(emergency);
            }
            
            // No handler in chain could process the emergency
            return false;
            
        } catch (Exception e) {
            // Log error and continue with chain
            System.err.printf("Error in handler %s: %s%n", 
                            getHandlerName(), e.getMessage());
            
            // Try next handler even if current one failed
            if (nextHandler != null) {
                return nextHandler.handle(emergency);
            }
            return false;
        }
    }
    
    /**
     * Determines if this handler can process the given emergency.
     * Must be implemented by concrete handlers.
     * 
     * @param emergency The emergency to evaluate
     * @return true if this handler can process the emergency
     */
    protected abstract boolean canHandle(Emergency emergency);
    
    /**
     * Processes the emergency. Called only if canHandle() returns true.
     * Must be implemented by concrete handlers.
     * 
     * @param emergency The emergency to process
     * @return true if emergency was successfully processed
     * @throws Exception if processing fails
     */
    protected abstract boolean processEmergency(Emergency emergency) throws Exception;
    
    /**
     * Returns the name of this handler for logging and identification.
     * 
     * @return Handler name
     */
    public abstract String getHandlerName();
    
    /**
     * Gets the next handler in the chain
     * 
     * @return Next handler or null if this is the last handler
     */
    public EmergencyHandler getNextHandler() {
        return nextHandler;
    }
}