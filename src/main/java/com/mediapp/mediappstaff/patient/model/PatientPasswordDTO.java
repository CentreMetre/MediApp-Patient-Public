package com.mediapp.mediappstaff.patient.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Used to expose the plaintext password of a patient to the user on password generation (e.g. patient creation or password reset).
 */
public class PatientPasswordDTO
{
    public PatientPasswordDTO(PatientResponseDTO patientResponseDTO, String plaintextPassword)
    {
        this.patientResponseDTO = patientResponseDTO;
        this.plaintextPassword = plaintextPassword;
    }

    /**
     * The patient entity to return, in a safe DTO format.
     */
    private final PatientResponseDTO patientResponseDTO;

    /**
     * The plaintext password to show the client for login. Annotated with {@link JsonProperty}
     * so that it can be serialised to JSON since there is no getter method.
     */
    @JsonProperty("plaintextPassword") // Needed to return the value ot the client since there's no getter for this field
    private final String plaintextPassword;

    public PatientResponseDTO getPatient()
    {
        return patientResponseDTO;
    }
}
