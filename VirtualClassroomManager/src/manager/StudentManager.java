package manager;

import model.Classroom;
import model.Student;

public class StudentManager {
    private static StudentManager instance;

    private StudentManager() {}

    public static StudentManager getInstance() {
        if (instance == null) instance = new StudentManager();
        return instance;
    }

    public void enrollStudent(Classroom classroom, Student student) {
        classroom.addStudent(student);
        System.out.println("Student [" + student.getId() + "] has been enrolled in [" + classroom.getName() + "].");
    }

    public void listStudents(Classroom classroom) {
        if (classroom.getStudents().isEmpty()) {
            System.out.println("No students in this classroom.");
            return;
        }
        System.out.println("Students in [" + classroom.getName() + "]:");
        classroom.getStudents().forEach(s -> System.out.println(s.getId()));
    }

    public void markAttendance(Classroom classroom, String studentId) {
        Student student = classroom.getStudents()
                                   .stream()
                                   .filter(s -> s.getId().equals(studentId))
                                   .findFirst()
                                   .orElse(null);
        if (student != null) {
            student.markAttendance();
            System.out.println("Attendance marked for student: " + studentId);
        } else {
            System.out.println("Student not found in classroom.");
        }
    }

    public void listAttendance(Classroom classroom) {
        System.out.println("Attendance for classroom: " + classroom.getName());
        classroom.getStudents().forEach(s ->
            System.out.println(s.getId() + " - " + s.getAttendanceCount() + " classes attended")
        );
    }
}
