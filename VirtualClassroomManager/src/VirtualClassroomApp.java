import java.util.Scanner;
import model.*;
import manager.*;
import observer.*;

public class VirtualClassroomApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClassroomManager classroomManager = ClassroomManager.getInstance();
        StudentManager studentManager = StudentManager.getInstance();
        AssignmentManager assignmentManager = AssignmentManager.getInstance();

        System.out.println("Welcome to Virtual Classroom Manager!");

        String input;
        do {
            System.out.print("Enter command: ");
            input = sc.nextLine();
            String[] tokens = input.split(" ", 3);
            String command = tokens[0];

            switch (command) {
                case "add_classroom":
                    classroomManager.addClassroom(tokens[1]);
                    break;

                case "add_student":
                    String studentId = tokens[1];
                    String className = tokens[2];
                    Classroom classroom = classroomManager.getClassroom(className);
                    if (classroom != null) {
                        studentManager.enrollStudent(classroom, new Student(studentId));
                    } else {
                        System.out.println("Classroom not found.");
                    }
                    break;

                case "schedule_assignment":
                    className = tokens[1];
                    String assignmentDetails = tokens[2];
                    classroom = classroomManager.getClassroom(className);
                    if (classroom != null) {
                        // Register a dashboard observer if none exists
                        classroom.addObserver(new Dashboard());
                        assignmentManager.scheduleAssignment(classroom, assignmentDetails);
                    } else {
                        System.out.println("Classroom not found.");
                    }
                    break;

                case "submit_assignment":
                    studentId = tokens[1];
                    className = tokens[2].split(" ")[0];
                    assignmentDetails = tokens[2].substring(className.length() + 1);
                    classroom = classroomManager.getClassroom(className);
                    if (classroom != null) {
                        assignmentManager.submitAssignment(classroom, studentId, assignmentDetails);
                    } else {
                        System.out.println("Classroom not found.");
                    }
                    break;

                case "mark_attendance":
                    studentId = tokens[1];
                    className = tokens[2];
                    classroom = classroomManager.getClassroom(className);
                    if (classroom != null) {
                        studentManager.markAttendance(classroom, studentId);
                    } else {
                        System.out.println("Classroom not found.");
                    }
                    break;

                case "list_attendance":
                    className = tokens[1];
                    classroom = classroomManager.getClassroom(className);
                    if (classroom != null) {
                        studentManager.listAttendance(classroom);
                    } else {
                        System.out.println("Classroom not found.");
                    }
                    break;

                case "list_classrooms":
                    classroomManager.listClassrooms();
                    break;

                case "list_students":
                    className = tokens[1];
                    classroom = classroomManager.getClassroom(className);
                    if (classroom != null) {
                        studentManager.listStudents(classroom);
                    } else {
                        System.out.println("Classroom not found.");
                    }
                    break;

                case "exit":
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid command.");
            }

        } while (!input.equals("exit"));

        sc.close();
    }
}
