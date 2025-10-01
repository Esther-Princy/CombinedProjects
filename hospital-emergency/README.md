# Smart Hospital Emergency Response System

A comprehensive hospital emergency management system implementing **Observer Pattern** and **Chain of Responsibility Pattern** to demonstrate professional software design and behavioral design patterns.

## 🏥 System Overview

This system coordinates emergency responses across multiple hospital departments using two key behavioral design patterns:

1. **Observer Pattern** - Notifies all relevant departments when emergencies occur
2. **Chain of Responsibility Pattern** - Processes emergencies based on priority levels

## 🎯 Design Patterns Implemented

### Observer Pattern
- **Subject**: `EmergencyNotificationCenter`
- **Observers**: `MedicalDepartment`, `SecurityDepartment`, `ITDepartment`
- **Benefits**: Loose coupling, easy to add new departments, real-time notifications

### Chain of Responsibility Pattern
- **Handlers**: `HighPriorityEmergencyHandler`, `MediumPriorityEmergencyHandler`, `LowPriorityEmergencyHandler`
- **Benefits**: Priority-based processing, easy to add new handlers, flexible emergency routing

## 🚨 Emergency Types & Priorities

| Emergency Type | Priority | Handler | Response Time |
|----------------|----------|---------|---------------|
| Cardiac Arrest | 1 | High Priority | < 2 minutes |
| Trauma | 2 | High Priority | < 3 minutes |
| Stroke | 3 | Medium Priority | < 5 minutes |
| Respiratory Failure | 4 | Medium Priority | < 4 minutes |
| Fire | 5 | Low Priority | < 10 minutes |
| Security Breach | 6 | Low Priority | < 8 minutes |
| System Failure | 7 | Low Priority | < 15 minutes |

## 🏗️ Architecture

```
HospitalEmergencySystem
├── Observer Pattern Components
│   ├── EmergencyNotificationCenter (Subject)
│   └── Departments (Observers)
│       ├── MedicalDepartment
│       ├── SecurityDepartment
│       └── ITDepartment
├── Chain of Responsibility Components
│   └── Emergency Handlers (Chain)
│       ├── HighPriorityEmergencyHandler
│       ├── MediumPriorityEmergencyHandler
│       └── LowPriorityEmergencyHandler
└── Domain Model
    ├── Emergency
    └── EmergencyType
```

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Running the Application

1. **Compile the project:**
   ```bash
   mvn compile
   ```

2. **Run the application:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.hospital.HospitalEmergencyApplication"
   ```

3. **Run tests:**
   ```bash
   mvn test
   ```

## 💻 Interactive Features

The application provides an interactive console interface with the following options:

1. **🚨 Report Emergency** - Report new emergencies with full details
2. **📊 View System Status** - Check system health and statistics
3. **🔍 Perform Health Check** - Comprehensive system diagnostics
4. **📋 View Emergency Types** - List all available emergency types
5. **🎭 Run Demo Scenarios** - Execute predefined emergency scenarios

## 🔧 Key Features

### Professional Software Design
- ✅ **Clean Architecture** - Separation of concerns and modular design
- ✅ **Defensive Programming** - Comprehensive input validation and error handling
- ✅ **Logging** - Professional logging throughout the system
- ✅ **Exception Handling** - Robust error management
- ✅ **Thread Safety** - Concurrent-safe observer management
- ✅ **Immutable Objects** - Thread-safe emergency objects

### Extensibility
- ✅ **Easy Department Addition** - Implement `EmergencyObserver` interface
- ✅ **Easy Handler Addition** - Extend `EmergencyHandler` abstract class
- ✅ **New Emergency Types** - Simply add to `EmergencyType` enum
- ✅ **Configurable Priorities** - Flexible priority-based routing

### Best Practices
- ✅ **SOLID Principles** - Single responsibility, open/closed, dependency inversion
- ✅ **Design Patterns** - Proper implementation of behavioral patterns
- ✅ **Documentation** - Comprehensive JavaDoc comments
- ✅ **Testing Ready** - Structured for unit and integration testing

## 📁 Project Structure

```
src/main/java/com/hospital/
├── HospitalEmergencyApplication.java    # Main application entry point
├── model/
│   ├── Emergency.java                   # Emergency domain object
│   └── EmergencyType.java              # Emergency type enumeration
├── observer/
│   ├── EmergencyObserver.java          # Observer interface
│   ├── EmergencySubject.java           # Subject interface
│   └── EmergencyNotificationCenter.java # Concrete subject
├── departments/
│   ├── MedicalDepartment.java          # Medical emergency observer
│   ├── SecurityDepartment.java         # Security emergency observer
│   └── ITDepartment.java               # IT emergency observer
├── chain/
│   ├── EmergencyHandler.java           # Abstract handler
│   └── handlers/
│       ├── HighPriorityEmergencyHandler.java
│       ├── MediumPriorityEmergencyHandler.java
│       └── LowPriorityEmergencyHandler.java
└── system/
    └── HospitalEmergencySystem.java    # Main system coordinator
```

## 🎯 Example Usage

```java
// Create the emergency system
HospitalEmergencySystem system = new HospitalEmergencySystem();

// Report a cardiac arrest emergency
Emergency emergency = new Emergency(
    EmergencyType.CARDIAC_ARREST,
    "ICU Room 205",
    "Patient experiencing cardiac arrest",
    "Nurse Johnson"
);

// System automatically:
// 1. Notifies all departments (Observer Pattern)
// 2. Routes to appropriate handler (Chain of Responsibility)
system.reportEmergency(emergency);
```

## 🔍 Design Pattern Benefits

### Observer Pattern Benefits
- **Loose Coupling**: Departments don't need to know about each other
- **Dynamic Relationships**: Can add/remove departments at runtime
- **Broadcast Communication**: One emergency notifies multiple departments
- **Open/Closed Principle**: Add new departments without modifying existing code

### Chain of Responsibility Benefits
- **Decoupling**: Sender doesn't need to know which handler will process the request
- **Flexibility**: Can change the chain order or add new handlers easily
- **Single Responsibility**: Each handler focuses on specific priority levels
- **Fail-Safe**: If one handler fails, the chain continues

## 🧪 Testing the System

The system includes comprehensive demo scenarios that showcase:

1. **High Priority Emergency** (Cardiac Arrest)
   - Immediate response from medical department
   - Code Blue activation
   - Crash cart dispatch

2. **Medium Priority Emergency** (Stroke)
   - Stroke team activation
   - CT scan preparation
   - Neurologist alert

3. **Low Priority Emergency** (System Failure)
   - IT team dispatch
   - Backup system activation
   - System diagnostics

## 🚀 Future Enhancements

The system is designed for easy extension:

- **New Departments**: Add `FireDepartment`, `MaintenanceDepartment`
- **New Emergency Types**: Add `CHEMICAL_SPILL`, `POWER_OUTAGE`
- **New Handlers**: Add `CriticalPriorityHandler` for level 0 emergencies
- **Integration**: Connect with external systems (911, hospital management)
- **Monitoring**: Add real-time dashboards and metrics
- **Mobile App**: Extend with mobile emergency reporting

## 📝 License

This project is created for educational purposes to demonstrate professional software design patterns and best practices.

## 👨‍💻 Author

Hospital Emergency System - Demonstrating Observer and Chain of Responsibility patterns with professional software engineering practices.