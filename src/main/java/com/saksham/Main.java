package com.saksham;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Appointment apt1 = new Appointment();
        apt1.setPatientName("Ravi Kumar");
        apt1.setDoctorName("Dr. Anita Desai");
        apt1.setTime(14, 30); // 2:30 PM
        apt1.displayAppointment();

        System.out.println();

        // Try invalid values
        Appointment apt2 = new Appointment();
        apt2.setPatientName(""); // Will show error
        apt2.setTime(25, 70); // Will show error
    }
}