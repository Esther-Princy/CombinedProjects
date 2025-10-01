package model;

import observer.Observer;
import java.util.*;

public class Classroom {
    private String name;
    private List<Student> students;
    private List<Assignment> assignments;
    private List<Observer> observers;

    public Classroom(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.assignments = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    public String getName() { return name; }
    public List<Student> getStudents() { return students; }
    public List<Assignment> getAssignments() { return assignments; }

    public void addStudent(Student s) { students.add(s); }
    public void addAssignment(Assignment a) { assignments.add(a); }

    // Observer methods
    public void addObserver(Observer o) { observers.add(o); }
    public void removeObserver(Observer o) { observers.remove(o); }
    public void notifyObservers(String message) {
        for (Observer o : observers) {
            o.update(message);
        }
    }
}
