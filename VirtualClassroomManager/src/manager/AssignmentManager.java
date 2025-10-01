package manager;

import model.Classroom;
import model.Assignment;
import observer.Observer;

public class AssignmentManager {
    private static AssignmentManager instance;

    private AssignmentManager() {}

    public static AssignmentManager getInstance() {
        if (instance == null) instance = new AssignmentManager();
        return instance;
    }

    public void scheduleAssignment(Classroom classroom, String details) {
        Assignment assignment = new Assignment(details);
        classroom.addAssignment(assignment);
        System.out.println("Assignment for [" + classroom.getName() + "] has been scheduled.");
    }

    public void submitAssignment(Classroom classroom, String studentId, String details) {
        Assignment assignment = classroom.getAssignments()
                                         .stream()
                                         .filter(a -> a.getDetails().equals(details))
                                         .findFirst()
                                         .orElse(null);
        if (assignment != null) {
            assignment.markSubmitted(studentId);
            System.out.println("Assignment submitted by Student [" + studentId + "] in [" + classroom.getName() + "].");
            // Notify observers
            classroom.notifyObservers("Student [" + studentId + "] submitted assignment [" + details + "]");
        } else {
            System.out.println("Assignment not found in [" + classroom.getName() + "].");
        }
    }
}
