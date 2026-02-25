package com.metropolitan.appointmentsystem.model;

public class Appointment {
    private String description;
    private boolean processingFailed = false;

    public Appointment(String description) {
        this.description = description;
    }

    public boolean isProcessingFailed() {
        return processingFailed;
    }

    public void setProcessingFailed(boolean processingFailed) {
        this.processingFailed = processingFailed;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "description='" + description + '\'' +
                ", processingFailed=" + processingFailed +
                '}';
    }
}
