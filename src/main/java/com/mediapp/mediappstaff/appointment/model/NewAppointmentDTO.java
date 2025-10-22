package com.mediapp.mediappstaff.appointment.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * This class is a DTO for creating helping to create a new appointment object. Should not be used for writing as it does not have all necessary fields.
 */
public class NewAppointmentDTO
{
    /**
     * The NHS number of the patient who this appointment belongs to
     */
    private String patientNhsNumber;

    /**
     * The date and time of the appointment
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime appointmentDateTime;

    /**
     * The ID of the doctor who this appointment is with.
     */
    private String staffId;

    /**
     * The name of the staff member/doctor who this appointment is with
     */
    private String staffName;

    /**
     * The location of the appointment.
     * Recommended to consist of surgery/hospital name, address, and postcode, but can have more data if needed.
     */
    private String location;

    /**
     * The title of the appointment, couple word summary of the reason for the appointment
     */
    private String title;

    /**
     * The description of the appointment, a concise detailed explanation of the reason for the appointment
     */
    private String description;

    public String getPatientNhsNumber()
    {
        return patientNhsNumber;
    }

    public void setPatientNhsNumber(String patientNhsNumber)
    {
        this.patientNhsNumber = patientNhsNumber;
    }

    public LocalDateTime getAppointmentDateTime()
    {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime)
    {
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getStaffId()
    {
        return staffId;
    }

    public void setStaffId(String staffId)
    {
        this.staffId = staffId;
    }

    public String getStaffName()
    {
        return staffName;
    }

    public void setStaffName(String staffName)
    {
        this.staffName = staffName;
    }

    public String getLocation()
    {
        return location;
    }

    public void setLocation(String location)
    {
        this.location = location;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getDescription()
    {
        return description;
    }

    public void setDescription(String description)
    {
        this.description = description;
    }
}