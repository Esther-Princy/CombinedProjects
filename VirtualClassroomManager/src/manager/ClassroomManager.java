package manager;

import model.Classroom;
import java.util.*;

public class ClassroomManager {
    private static ClassroomManager instance;
    private Map<String, Classroom> classrooms;

    private ClassroomManager() {
        classrooms = new HashMap<>();
    }

    public static ClassroomManager getInstance() {
        if (instance == null) {
            instance = new ClassroomManager();
        }
        return instance;
    }

    public void addClassroom(String name) {
        if (!classrooms.containsKey(name)) {
            classrooms.put(name, new Classroom(name));
            System.out.println("Classroom [" + name + "] has been created.");
        } else {
            System.out.println("Classroom already exists.");
        }
    }

    public Classroom getClassroom(String name) {
        return classrooms.get(name);
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            System.out.println("No classrooms available.");
            return;
        }
        System.out.println("Classrooms:");
        classrooms.keySet().forEach(System.out::println);
    }

    public void removeClassroom(String name) {
        if (classrooms.remove(name) != null) {
            System.out.println("Classroom [" + name + "] removed.");
        } else {
            System.out.println("Classroom not found.");
        }
    }
}
