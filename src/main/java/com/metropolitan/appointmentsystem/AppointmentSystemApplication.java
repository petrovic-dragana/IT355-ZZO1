package com.metropolitan.appointmentsystem;

import com.metropolitan.appointmentsystem.model.Appointment;
import com.metropolitan.appointmentsystem.services.AppointmentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})public class AppointmentSystemApplication {

    public static void main(String[] args) {

        SpringApplication.run(AppointmentSystemApplication.class, args);
    }
    @Bean
    public CommandLineRunner testApp(AppointmentService service) {
        return (args) -> {
            System.out.println("--- TEST 1: ISPRAVAN SASTANAK ---");
            Appointment ispravan = new Appointment("Pregled kod zubara");
            service.processAppointment(ispravan);
            System.out.println("Ishod: Neuspeh = " + ispravan.isProcessingFailed());

            System.out.println("\n---------------------------------\n");

            System.out.println("--- TEST 2: NEISPRAVAN SASTANAK (Prazan opis) ---");
            Appointment neispravan = new Appointment("");

            try {
                service.processAppointment(neispravan);
            } catch (Exception e) {
                System.out.println("Glavni program: Uhvaćen izuzetak koji je servis bacio.");
            }

            System.out.println("Ishod: Neuspeh = " + neispravan.isProcessingFailed());
        };
    }

}
