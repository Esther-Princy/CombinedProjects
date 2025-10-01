package model;

public class Student {
    private String id;
    private int attendanceCount;

    public Student(String id) {
        this.id = id;
        this.attendanceCount = 0;
    }

    public String getId() { return id; }

    public void markAttendance() {
        attendanceCount++;
    }

    public int getAttendanceCount() {
        return attendanceCount;
    }
}
