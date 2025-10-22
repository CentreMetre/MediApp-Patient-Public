package com.mediapp.mediappstaff.appointment.service;

import com.mediapp.mediappstaff.appointment.model.Appointment;
import com.mediapp.mediappstaff.appointment.model.AppointmentResponse;
import com.mediapp.mediappstaff.appointment.model.AppointmentStatus;
import com.mediapp.mediappstaff.appointment.model.NewAppointmentDTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentService
{
    /**
     * Save an appointment to the database.
     * @param appointment The appointment to save.
     * @return The saved appointment.
     */
    AppointmentResponse createAppointment(NewAppointmentDTO appointment);

    /**
     * Retrieve all appointments for a patient with the given NHS number in order of newest first.
     * @param NhsNumber The NHS number of the patient to find appointments for.
     * @return A list of appointments for the patient with the given NHS number, in descending order (newest first).
     */
    List<AppointmentResponse> getAppointmentsByPatientNhsNumberNewestFirst(String NhsNumber);

    /**
     * Get an appointment by its ID.
     * @param appointmentId The ID of the appointment to retrieve.
     * @return The appointment if it exists.
     */
    AppointmentResponse getAppointmentById(UUID appointmentId);

    /**
     * Update the status of an appointment.
     * @param appointmentId The ID of the appointment to change.
     * @param status The new status of the appointment.
     * @return The updated appointment.
     */
    AppointmentResponse updateAppointmentStatus(UUID appointmentId, AppointmentStatus status);

    AppointmentResponse changeAppointmentDateTime(UUID appointmentId, LocalDateTime localDateTime);

    List<AppointmentResponse> getAppointmentsByStatus(AppointmentStatus status);

    List<AppointmentResponse> getAppointmentsByStatusAndNhsNumber(AppointmentStatus status, String nhsNumber);
}
