package com.metropolitan.appointmentsystem.services;

import com.metropolitan.appointmentsystem.model.Appointment;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {
    public void processAppointment(Appointment appointment) {
        System.out.println("Servis: Počinje obrada sastanka ...");
        if (appointment.getDescription() == null || appointment.getDescription().isBlank()) {
            throw new RuntimeException("Greška: Nije uneta vrednost za opis sastanka!");

        }
        System.out.println("Servis: Sastanak je uspešno obrađen.");
    }
}
