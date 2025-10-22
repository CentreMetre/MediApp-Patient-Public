package com.mediapp.mediappstaff.patient.service;

import com.mediapp.mediappstaff.patient.model.*;

import java.time.LocalDate;
import java.util.List;

public interface PatientService
{
    /**
     * Used to retrieve a patient by their NHS number.
     * @param nhsNumber The patient's NHS number.
     * @return The PatientResponseDTO object containing the patient information.
     */
    PatientResponseDTO getPatientByNhsNumber(String nhsNumber);

    /**
     * Used to retrieve a raw patient entity by their NHS number.
     * @param nhsNumber The patient's NHS number.
     * @return The Patient entity containing the patient information.
     */
    Patient getPatientEntityByNhsNumber(String nhsNumber);

    /**
     * Save a new patient to the database.
     * @param newPatientDTO The patient to save.
     * @return a {@link PatientPasswordDTO} to return the patient object and the plaintext password for the patient to use.
     */
    PatientPasswordDTO createPatient(NewPatientDTO newPatientDTO);

    /**
     * Find a patient by their information.
     * @param firstName The first name of the patient.
     * @param lastName The last name of the patient.
     * @param dateOfBirth The patients date of birth.
     * @return A list of patients containing the supplied information.
     */
    List<PatientResponseDTO> searchPatients(String firstName, String lastName, LocalDate dateOfBirth);
}
