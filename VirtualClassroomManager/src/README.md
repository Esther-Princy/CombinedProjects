# Virtual Classroom Manager

A **terminal-based application** for managing virtual classrooms, built with **Java**.  
This project demonstrates **Object-Oriented Programming (OOP)** principles, **SOLID design**, and design patterns like **Singleton** and **Observer**.

---

## Features

1. **Classroom Management**
   - Add, list, and remove virtual classrooms.
2. **Student Management**
   - Enroll students in classrooms.
   - List students in each classroom.
   - Track student attendance.
3. **Assignment Management**
   - Schedule assignments for classrooms.
   - Students can submit assignments.
   - Observer pattern automatically notifies dashboards on submissions.
4. **Attendance**
   - Mark student attendance.
   - View attendance for each classroom.

---

## Design Patterns Used


 Singleton  - Managers (`ClassroomManager`, `StudentManager`, `AssignmentManager`)  Ensures only one instance of each manager exists for consistent data handling 
 Observer   - `Classroom` and `Dashboard` - Automatically notifies dashboards when assignments are submitted 
 OOP/SOLID  - All classes - Encapsulation, modularity, maintainable and extendable code 

---

## Folder Structure

VirtualClassroomManager
└─ src
├─ model
│ ├─ Student.java
│ ├─ Classroom.java
│ └─ Assignment.java
├─ manager
│ ├─ ClassroomManager.java
│ ├─ StudentManager.java
│ └─ AssignmentManager.java
├─ observer
│ ├─ Observer.java
│ └─ Dashboard.java
└─ VirtualClassroomApp.java

## Running

1. Navigate to the `src` folder:

```bash
cd path/to/VirtualClassroomManager/src
javac model\*.java manager\*.java observer\*.java VirtualClassroomApp.java
java VirtualClassroomApp


