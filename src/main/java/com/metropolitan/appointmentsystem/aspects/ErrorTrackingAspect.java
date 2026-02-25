package com.metropolitan.appointmentsystem.aspects;

import com.metropolitan.appointmentsystem.model.Appointment;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ErrorTrackingAspect {

    @AfterThrowing(
            pointcut = "execution(* com.metropolitan.appointmentsystem.services.AppointmentService.processAppointment(..)) && args(appointment)",
            throwing = "ex"
    )
    public void trackError(Appointment appointment, Throwable ex) {
        System.out.println(">>> ASPEKT: Uhvaćen izuzetak! Obeležavam sastanak kao neuspešan.");
        appointment.setProcessingFailed(true);
        System.err.println(">>> Log greške: " + ex.getMessage());
    }
}
