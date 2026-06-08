package com.saksham;

public class Appointment {
    private String patientName;
    private String doctorName;
    private int hour; // 0 to 23 (24-hour format)
    private int minute; // 0 to 59
    public void setPatientName(String patientName) {
        if (patientName != null && patientName.length() > 0) {
            this.patientName = patientName;
        } else {
            System.out.println("Error: Patient name cannot be empty!");
        }
    }
    public void setDoctorName(String doctorName) {
        if (doctorName != null && doctorName.length() > 0) {
            this.doctorName = doctorName;
        } else {
            System.out.println("Error: Doctor name cannot be empty!");
        }
    }
    public void setTime(int hour, int minute) {
        if (hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59) {
            this.hour = hour;
            this.minute = minute;
        } else {
            System.out.println("Error: Invalid time!");
        }
    }
    public String getPatientName() { return patientName; }
    public String getDoctorName() { return doctorName; }
    public int getHour() { return hour; }
    public int getMinute() { return minute; }
    public void displayAppointment() {
        System.out.println("Appointment Details:");
        System.out.println(" Patient: " + patientName);
        System.out.println(" Doctor: " + doctorName);
        System.out.printf(" Time: %d:%02d%n", hour, minute);
    }
}