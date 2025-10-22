package com.mediapp.mediappstaff.patient.model;

import java.time.LocalDateTime;

/**
 * DTO used for searching for a patient.
 */
public class PatientSearchDTO
{
    /**
     * The NHS number of the patient. Can be used in the search,
     * but more so designed to link to the patient via
     * {@link com.mediapp.mediappstaff.patient.service.PatientService#getPatientByNhsNumber(String)}.
     */
    private String nhsNumber;

    /**
     * The first name of the patient.
     */
    private String firstName;

    /**
     * The last name of the patient.
     */
    private String lastName;

    /**
     * The date of birth of the patient.
     */
    private LocalDateTime dateOfBirth;


    public String getFirstName()
    {
        return firstName;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public LocalDateTime getDateOfBirth()
    {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDateTime dateOfBirth)
    {
        this.dateOfBirth = dateOfBirth;
    }
}
