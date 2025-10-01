package com.hospital;

import com.hospital.model.Emergency;
import com.hospital.model.EmergencyType;
import com.hospital.system.HospitalEmergencySystem;
import java.util.Scanner;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main application class for the Smart Hospital Emergency Response System.
 * Provides an interactive console interface for testing the system.
 * 
 * This application demonstrates:
 * 1. Observer Pattern - Multiple departments responding to emergencies
 * 2. Chain of Responsibility Pattern - Priority-based emergency handling
 * 
 * Features:
 * - Interactive emergency reporting
 * - System status monitoring
 * - Comprehensive error handling
 * - Professional logging
 * 
 * @author Hospital Emergency System
 * @version 1.0
 */
public class HospitalEmergencyApplication {
    
    private static final Logger LOGGER = Logger.getLogger(HospitalEmergencyApplication.class.getName());
    private static final Scanner scanner = new Scanner(System.in);
    private static HospitalEmergencySystem emergencySystem;
    
    /**
     * Main entry point for the application
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        try {
            // Initialize logging
            configureLogging();
            
            // Display welcome message
            displayWelcomeMessage();
            
            // Initialize the emergency system
            emergencySystem = new HospitalEmergencySystem();
            
            // Start interactive menu
            runInteractiveMenu();
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Fatal error in application", e);
            System.err.println("❌ Fatal error occurred. Please check logs for details.");
        } finally {
            // Cleanup resources
            if (scanner != null) {
                scanner.close();
            }
            LOGGER.info("Application terminated");
        }
    }
    
    /**
     * Configures logging for the application
     */
    private static void configureLogging() {
        // Set logging level to INFO for cleaner console output
        Logger.getLogger("com.hospital").setLevel(Level.INFO);
    }
    
    /**
     * Displays welcome message and system information
     */
    private static void displayWelcomeMessage() {
        System.out.println("=".repeat(80));
        System.out.println("🏥 SMART HOSPITAL EMERGENCY RESPONSE SYSTEM");
        System.out.println("=".repeat(80));
        System.out.println("Design Patterns Implemented:");
        System.out.println("  🔍 Observer Pattern - Department notification system");
        System.out.println("  ⛓️  Chain of Responsibility - Priority-based emergency handling");
        System.out.println();
        System.out.println("System Features:");
        System.out.println("  ✅ Real-time emergency notifications");
        System.out.println("  ✅ Priority-based emergency processing");
        System.out.println("  ✅ Multi-department coordination");
        System.out.println("  ✅ Comprehensive logging and monitoring");
        System.out.println("=".repeat(80));
        System.out.println();
    }
    
    /**
     * Runs the interactive menu system
     */
    private static void runInteractiveMenu() {
        boolean running = true;
        
        while (running) {
            try {
                displayMenu();
                int choice = getUserChoice();
                
                switch (choice) {
                    case 1:
                        reportEmergency();
                        break;
                    case 2:
                        displaySystemStatus();
                        break;
                    case 3:
                        performSystemHealthCheck();
                        break;
                    case 4:
                        displayEmergencyTypes();
                        break;
                    case 5:
                        runDemoScenarios();
                        break;
                    case 0:
                        running = false;
                        System.out.println("👋 Thank you for using the Hospital Emergency System!");
                        break;
                    default:
                        System.out.println("❌ Invalid choice. Please try again.");
                }
                
                if (running) {
                    System.out.println("\nPress Enter to continue...");
                    scanner.nextLine();
                }
                
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Error in menu operation", e);
                System.out.println("❌ An error occurred: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }
    
    /**
     * Displays the main menu
     */
    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🏥 HOSPITAL EMERGENCY SYSTEM - MAIN MENU");
        System.out.println("=".repeat(50));
        System.out.println("1. 🚨 Report Emergency");
        System.out.println("2. 📊 View System Status");
        System.out.println("3. 🔍 Perform Health Check");
        System.out.println("4. 📋 View Emergency Types");
        System.out.println("5. 🎭 Run Demo Scenarios");
        System.out.println("0. 🚪 Exit System");
        System.out.println("=".repeat(50));
        System.out.print("Enter your choice (0-5): ");
    }
    
    /**
     * Gets user choice with input validation
     * 
     * @return Valid user choice
     */
    private static int getUserChoice() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1; // Invalid choice
        }
    }
    
    /**
     * Handles emergency reporting through user input
     */
    private static void reportEmergency() {
        System.out.println("\n🚨 EMERGENCY REPORTING SYSTEM");
        System.out.println("=".repeat(40));
        
        try {
            // Get emergency type
            EmergencyType type = selectEmergencyType();
            if (type == null) return;
            
            // Get location
            System.out.print("📍 Enter emergency location: ");
            String location = scanner.nextLine().trim();
            if (location.isEmpty()) {
                System.out.println("❌ Location cannot be empty.");
                return;
            }
            
            // Get description
            System.out.print("📝 Enter emergency description: ");
            String description = scanner.nextLine().trim();
            if (description.isEmpty()) {
                System.out.println("❌ Description cannot be empty.");
                return;
            }
            
            // Get reporter
            System.out.print("👤 Enter your name/ID: ");
            String reporter = scanner.nextLine().trim();
            if (reporter.isEmpty()) {
                System.out.println("❌ Reporter information cannot be empty.");
                return;
            }
            
            // Create and report emergency
            Emergency emergency = new Emergency(type, location, description, reporter);
            
            System.out.println("\n🚨 Processing emergency...");
            emergencySystem.reportEmergency(emergency);
            
            System.out.println("\n✅ Emergency has been reported and processed successfully!");
            System.out.println("📋 Emergency ID: " + emergency.getId());
            
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error reporting emergency", e);
            System.out.println("❌ Error reporting emergency: " + e.getMessage());
        }
    }
    
    /**
     * Allows user to select emergency type
     * 
     * @return Selected emergency type or null if cancelled
     */
    private static EmergencyType selectEmergencyType() {
        System.out.println("\n📋 SELECT EMERGENCY TYPE:");
        System.out.println("-".repeat(30));
        
        EmergencyType[] types = EmergencyType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.printf("%d. %s\n", i + 1, types[i]);
        }
        System.out.println("0. Cancel");
        
        System.out.print("\nEnter choice (0-" + types.length + "): ");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            
            if (choice == 0) {
                System.out.println("Emergency reporting cancelled.");
                return null;
            }
            
            if (choice >= 1 && choice <= types.length) {
                return types[choice - 1];
            } else {
                System.out.println("❌ Invalid choice.");
                return null;
            }
            
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input. Please enter a number.");
            return null;
        }
    }
    
    /**
     * Displays current system status
     */
    private static void displaySystemStatus() {
        System.out.println("\n📊 SYSTEM STATUS");
        System.out.println("=".repeat(30));
        System.out.println(emergencySystem.getSystemStatus());
        System.out.println("System Health: " + (emergencySystem.performHealthCheck() ? "✅ HEALTHY" : "❌ UNHEALTHY"));
        System.out.println("Active: " + (emergencySystem.isSystemActive() ? "🟢 YES" : "🔴 NO"));
    }
    
    /**
     * Performs and displays system health check
     */
    private static void performSystemHealthCheck() {
        System.out.println("\n🔍 PERFORMING SYSTEM HEALTH CHECK");
        System.out.println("=".repeat(40));
        
        boolean healthy = emergencySystem.performHealthCheck();
        
        System.out.println("\n📋 Health Check Results:");
        System.out.println("Overall Status: " + (healthy ? "✅ HEALTHY" : "❌ UNHEALTHY"));
        System.out.println("Registered Departments: " + emergencySystem.getRegisteredDepartmentCount());
        System.out.println("System Active: " + (emergencySystem.isSystemActive() ? "✅ YES" : "❌ NO"));
    }
    
    /**
     * Displays all available emergency types
     */
    private static void displayEmergencyTypes() {
        System.out.println("\n📋 AVAILABLE EMERGENCY TYPES");
        System.out.println("=".repeat(50));
        
        for (EmergencyType type : EmergencyType.values()) {
            System.out.printf("🚨 %-20s | Priority: %d | %s\n", 
                            type.name(), 
                            type.getPriority(), 
                            type.getDescription());
        }
        
        System.out.println("\nNote: Lower priority number = Higher urgency");
    }
    
    /**
     * Runs predefined demo scenarios to showcase system capabilities
     */
    private static void runDemoScenarios() {
        System.out.println("\n🎭 RUNNING DEMO SCENARIOS");
        System.out.println("=".repeat(40));
        
        try {
            // Scenario 1: High Priority - Cardiac Arrest
            System.out.println("\n🎬 Scenario 1: Cardiac Arrest in ICU");
            Emergency cardiacEmergency = new Emergency(
                EmergencyType.CARDIAC_ARREST,
                "ICU Room 205",
                "Patient experiencing cardiac arrest, immediate CPR required",
                "Nurse Johnson"
            );
            emergencySystem.reportEmergency(cardiacEmergency);
            
            Thread.sleep(2000); // Pause for readability
            
            // Scenario 2: Medium Priority - Stroke
            System.out.println("\n🎬 Scenario 2: Stroke in Emergency Department");
            Emergency strokeEmergency = new Emergency(
                EmergencyType.STROKE,
                "Emergency Department Bed 12",
                "Patient showing signs of acute stroke, slurred speech and weakness",
                "Dr. Smith"
            );
            emergencySystem.reportEmergency(strokeEmergency);
            
            Thread.sleep(2000); // Pause for readability
            
            // Scenario 3: Low Priority - System Failure
            System.out.println("\n🎬 Scenario 3: System Failure in Radiology");
            Emergency systemEmergency = new Emergency(
                EmergencyType.SYSTEM_FAILURE,
                "Radiology Department",
                "MRI machine system failure, unable to process scans",
                "IT Support"
            );
            emergencySystem.reportEmergency(systemEmergency);
            
            System.out.println("\n✅ All demo scenarios completed successfully!");
            
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Error running demo scenarios", e);
            System.out.println("❌ Error running demo scenarios: " + e.getMessage());
        }
    }
}