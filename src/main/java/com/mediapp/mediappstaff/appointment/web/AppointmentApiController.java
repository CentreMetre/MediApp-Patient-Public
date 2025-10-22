package com.mediapp.mediappstaff.appointment.web;

import com.mediapp.mediappstaff.appointment.model.Appointment;
import com.mediapp.mediappstaff.appointment.model.AppointmentResponse;
import com.mediapp.mediappstaff.appointment.model.AppointmentStatus;
import com.mediapp.mediappstaff.appointment.model.NewAppointmentDTO;
import com.mediapp.mediappstaff.appointment.service.AppointmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentApiController
{
    Logger logger = LoggerFactory.getLogger(AppointmentApiController.class);

    private final AppointmentService appointmentService;

    public AppointmentApiController(AppointmentService appointmentService)
    {
        this.appointmentService = appointmentService;
    }

    /**
     *
     * @param newAppointment
     * @return A response
     */
    @PostMapping("/create")
    public ResponseEntity<AppointmentResponse> createAppointment(@RequestBody NewAppointmentDTO newAppointment)
    {
        logger.info("Creating new appointment for patient with NHS Number: {}", newAppointment.getPatientNhsNumber());
        AppointmentResponse createdAppointment = appointmentService.createAppointment(newAppointment);

        return new ResponseEntity<>(createdAppointment, HttpStatusCode.valueOf(201));
    }

    /**
     * Retrieves and a list of appointments, in the order of newest first, to send back to the client.
     * @param nhsNumber The NHS Number of the patient whose appointments need to be retrieved
     * @return a {@link org.springframework.http.ResponseEntity} containing a {@link java.util.List}
     * of {@link Appointment} objects, representing the patient's appointments ordered newest first.
     */
    @GetMapping("/{nhsNumber}")
    public ResponseEntity<List<AppointmentResponse>> retrievePatientAppointmentsNewestFirst(@PathVariable String nhsNumber)
    {
        List<AppointmentResponse> appointments = appointmentService.getAppointmentsByPatientNhsNumberNewestFirst(nhsNumber); // Get appointments

        return new ResponseEntity<>(appointments, HttpStatus.OK); //Return appointments with OK status
    }

    @GetMapping("/status-optional-nhs-number")
    public ResponseEntity<List<AppointmentResponse>> retrieveAppointmentsByStatusAndOptionalNhsNumber(@RequestParam AppointmentStatus status, @RequestParam(required = false) String nhsNumber)
    {
        if (nhsNumber != null && !nhsNumber.isEmpty()) {
            List<AppointmentResponse> appointments = appointmentService.getAppointmentsByStatusAndNhsNumber(status, nhsNumber);
            logger.info("Retrieving appointments for patient with NHS Number: {} and status: {}", nhsNumber, status);
            return new ResponseEntity<>(appointments, HttpStatus.OK);
        }

        List<AppointmentResponse> appointments = appointmentService.getAppointmentsByStatus(status);
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }
}
