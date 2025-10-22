package com.mediapp.mediappstaff.appointment.repository;

import com.mediapp.mediappstaff.appointment.model.Appointment;
import com.mediapp.mediappstaff.appointment.model.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID>
{
    /**
     * Get all appointments for a patient with the given NHS number.
     * @param patientNhsNumber The patient NHS number to find appointments for.
     * @return A {@link List<Appointment>} of appointments for the patient with the given NHS number.
     */
    List<Appointment> getAppointmentsByPatientNhsNumberOrderByDateTimeDesc(String patientNhsNumber);

    /**
     * Get all appointments for a specific patient with the given NHS number and after a specific date and time.
     * @param patientNhsNumber The patient NHS number to find appointments for.
     * @param time The time to find appointments after.
     * @return A {@link List<Appointment>} of appointments that meet the given parameters
     */
    List<Appointment> findByPatientNhsNumberAndDateTimeGreaterThanEqual(String patientNhsNumber, LocalDateTime time);


    /**
     * Change the status of an appointment with the given ID to the given status.
     * @param appointmentId The ID of the appointment to change.
     * @param status The new status of the appointment.
     * @return The number of rows affected by the update. (should always be 1 for this operation)
     */
    @Modifying
    @Query("UPDATE Appointment a SET a.status = :status WHERE a.id = :appointmentId")
    int changeAppointmentStatus(UUID appointmentId, AppointmentStatus status);

    List<Appointment> findAppointmentByStatus(AppointmentStatus status);

    List<Appointment> findAppointmentByStatusAndPatient_NhsNumber(AppointmentStatus status, String nhsNumber);
}
