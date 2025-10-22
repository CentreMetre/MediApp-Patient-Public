package com.mediapp.mediappstaff.patient.util;

import com.mediapp.mediappstaff.patient.model.NewPatientDTO;
import com.mediapp.mediappstaff.patient.model.Patient;
import com.mediapp.mediappstaff.patient.model.PatientPasswordDTO;
import com.mediapp.mediappstaff.patient.model.PatientResponseDTO;

public class PatientMapperUtil
{
    public static PatientResponseDTO toPatientResponseDTO(Patient patient)
    {
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();
        patientResponseDTO.setNhsNumber(patient.getNhsNumber());
        patientResponseDTO.setFirstName(patient.getFirstName());
        patientResponseDTO.setLastName(patient.getLastName());
        patientResponseDTO.setMiddleNames(patient.getMiddleNames());
        patientResponseDTO.setDateOfBirth(patient.getDateOfBirth());
        patientResponseDTO.setSex(patient.getSex());
        patientResponseDTO.setHomeAddress(patient.getHomeAddress().toString());
        patientResponseDTO.setPhoneNumber(patient.getPhoneNumber());
        patientResponseDTO.setEmailAddress(patient.getEmailAddress());
        return patientResponseDTO;
    }

    public static PatientPasswordDTO toPatientPasswordDTO(PatientResponseDTO patientResponseDTO, String plainTextPassword)
    {
        return new PatientPasswordDTO(patientResponseDTO, plainTextPassword);
    }

    public static Patient toPatient(NewPatientDTO newPatientDTO)
    {
        Patient patient = new Patient();
        patient.setNhsNumber(newPatientDTO.getNhsNumber());
        patient.setFirstName(newPatientDTO.getFirstName());
        patient.setLastName(newPatientDTO.getLastName());
        patient.setMiddleNames(newPatientDTO.getMiddleNames());
        patient.setDateOfBirth(newPatientDTO.getDateOfBirth());
        patient.setSex(newPatientDTO.getSex());
        patient.setHomeAddress(newPatientDTO.getHomeAddress());
        patient.setPhoneNumber(newPatientDTO.getPhoneNumber());
        patient.setEmailAddress(newPatientDTO.getEmailAddress());
        return patient;
    }
}
