package com.mediapp.mediappstaff.appointment.service;

import com.mediapp.mediappstaff.appointment.AppointmentMapperUtil;
import com.mediapp.mediappstaff.appointment.model.Appointment;
import com.mediapp.mediappstaff.appointment.model.AppointmentResponse;
import com.mediapp.mediappstaff.appointment.model.AppointmentStatus;
import com.mediapp.mediappstaff.appointment.model.NewAppointmentDTO;
import com.mediapp.mediappstaff.appointment.repository.AppointmentRepository;
import com.mediapp.mediappstaff.patient.service.PatientService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class DefaultAppointmentService implements AppointmentService
{
    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;

    public DefaultAppointmentService(AppointmentRepository appointmentRepository, PatientService patientService)
    {
        this.appointmentRepository = appointmentRepository;
        this.patientService = patientService;
    }

    @Override
    @Transactional(readOnly = false, transactionManager = "patientTransactionManager")
    public AppointmentResponse createAppointment(NewAppointmentDTO dto)
    {
        Appointment appointment = new Appointment();
        appointment.setPatient(patientService.getPatientEntityByNhsNumber(dto.getPatientNhsNumber()));
        appointment.setDateTime(dto.getAppointmentDateTime());
        appointment.setStaffId(dto.getStaffId());
        appointment.setStaffName(dto.getStaffName());
        appointment.setLocation(dto.getLocation());
        appointment.setTitle(dto.getTitle());
        appointment.setDescription(dto.getDescription());
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        Appointment createdAppointment = appointmentRepository.save(appointment);

        return AppointmentMapperUtil.toAppointmentResponse(createdAppointment);
    }

    @Override
    @Transactional(readOnly = true, transactionManager = "patientTransactionManager")
    public List<AppointmentResponse> getAppointmentsByPatientNhsNumberNewestFirst(String nhsNumber)
    {
        List<Appointment> appointments = appointmentRepository.getAppointmentsByPatientNhsNumberOrderByDateTimeDesc(nhsNumber);

        List<AppointmentResponse> appointmentResponses = new ArrayList<>();

        for (Appointment appointment : appointments)
        {
            appointmentResponses.add(AppointmentMapperUtil.toAppointmentResponse(appointment));
        }

        return appointmentResponses;
    }

    @Override
    @Transactional(readOnly = true, transactionManager = "patientTransactionManager")
    public AppointmentResponse getAppointmentById(UUID appointmentId)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + appointmentId));

        return AppointmentMapperUtil.toAppointmentResponse(appointment);
    }

    @Override
    @Transactional(readOnly = false, transactionManager = "patientTransactionManager")
    public AppointmentResponse updateAppointmentStatus(UUID appointmentId, AppointmentStatus status)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + appointmentId));

        appointment.setStatus(status);

        appointmentRepository.save(appointment);

        return AppointmentMapperUtil.toAppointmentResponse(appointment);
    }

    @Override
    @Transactional(readOnly = false, transactionManager = "patientTransactionManager")
    public AppointmentResponse changeAppointmentDateTime(UUID appointmentId, LocalDateTime localDateTime)
    {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found with ID: " + appointmentId));

        appointment.setDateTime(localDateTime);

        appointmentRepository.save(appointment);

        return AppointmentMapperUtil.toAppointmentResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getAppointmentsByStatus(AppointmentStatus status)
    {
        return appointmentRepository.findAppointmentByStatus(status)
                .stream()
                .map(AppointmentMapperUtil::toAppointmentResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> getAppointmentsByStatusAndNhsNumber(AppointmentStatus status, String nhsNumber)
    {
        return appointmentRepository.findAppointmentByStatusAndPatient_NhsNumber(status, nhsNumber)
                .stream()
                .map(AppointmentMapperUtil::toAppointmentResponse)
                .toList();

    }
}
