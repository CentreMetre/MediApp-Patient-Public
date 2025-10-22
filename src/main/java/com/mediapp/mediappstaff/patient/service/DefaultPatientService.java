package com.mediapp.mediappstaff.patient.service;

import com.mediapp.mediappstaff.config.security.model.Permissions;
import com.mediapp.mediappstaff.patient.model.*;
import com.mediapp.mediappstaff.patient.repository.PatientRepository;
import com.mediapp.mediappstaff.patient.util.NhsNumberUtil;
import com.mediapp.mediappstaff.patient.util.PatientMapperUtil;
import com.mediapp.mediappstaff.service.PasswordService;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(transactionManager = "patientTransactionManager")
public class DefaultPatientService implements PatientService
{
    private final PatientRepository patientRepository;
    private final PasswordService passwordService;

    public DefaultPatientService(PatientRepository patientRepository, PasswordService passwordService)
    {
        this.patientRepository = patientRepository;
        this.passwordService = passwordService;
    }

    @Override
    @Transactional(transactionManager = "patientTransactionManager", readOnly = true)
    public PatientResponseDTO getPatientByNhsNumber(String nhsNumber)
    {
        String validNhsNumber = NhsNumberUtil.validateAndNormalise(nhsNumber);
        if (!patientRepository.existsByNhsNumber(validNhsNumber))
        {
            throw new EntityNotFoundException("Patient not found with NHS number: " + nhsNumber);
        }

        return PatientMapperUtil.toPatientResponseDTO(patientRepository.findByNhsNumber(validNhsNumber));
    }

    @Override
    public PatientPasswordDTO createPatient(NewPatientDTO newPatientDTO)
    {
        if (patientRepository.existsByNhsNumber(newPatientDTO.getNhsNumber()))
        {
            throw new EntityExistsException("Patient already exists with NHS number: " + newPatientDTO.getNhsNumber());
        }

        newPatientDTO.setNhsNumber(NhsNumberUtil.validateAndNormalise(newPatientDTO.getNhsNumber()));

        Patient patient = PatientMapperUtil.toPatient(newPatientDTO);

        patient.setMustUpdatePassword(true);

        String plainTextPassword = passwordService.generatePassword();
        String hashedAndSaltedPassword = passwordService.hashAndSaltPassword(plainTextPassword);
        patient.setPassword(hashedAndSaltedPassword);

        Set<Permissions> permissions = new HashSet<>();

        permissions.add(Permissions.CAN_UPDATE_PATIENTS);
        permissions.add(Permissions.CAN_READ_PATIENTS);
        permissions.add(Permissions.CAN_READ_APPOINTMENTS);
        permissions.add(Permissions.CAN_UPDATE_APPOINTMENTS);

        patient.setPermissions(permissions);

        patientRepository.save(patient);

        PatientPasswordDTO patientPasswordDTO = PatientMapperUtil.toPatientPasswordDTO(
                PatientMapperUtil.toPatientResponseDTO(patient), plainTextPassword);

        plainTextPassword = null; // used to encourage garbage collection of the password

        return patientPasswordDTO;
    }

    @Override
    @Transactional(transactionManager = "patientTransactionManager", readOnly = true)
    public List<PatientResponseDTO> searchPatients(String firstName, String lastName, LocalDate dateOfBirth)
    {
        if (firstName != null && firstName.isBlank())
        {
            firstName = null;
        }
        if (lastName != null && lastName.isBlank())
        {
            lastName = null;
        }

        if (firstName == null && lastName == null && dateOfBirth == null)
        {
            throw new IllegalArgumentException("At least one search parameter must be provided.");
        }

        if (lastName == null && firstName == null && dateOfBirth != null)
        {
            return patientRepository.findByDateOfBirth(dateOfBirth)
                    .stream()
                    .map(PatientMapperUtil::toPatientResponseDTO)
                    .toList();
        }

        return patientRepository.findSimilarPatients(firstName, lastName, dateOfBirth).stream()
                .map(PatientMapperUtil::toPatientResponseDTO)
                .toList();
    }

    @Transactional(transactionManager = "patientTransactionManager", readOnly = true)
    public void validatePatientExists(String nhsNumber)
    {
        if (!patientRepository.existsByNhsNumber(nhsNumber))
        {
            throw new EntityExistsException("Patient not found with NHS number: " + nhsNumber);
        }
    }

    @Override
    public Patient getPatientEntityByNhsNumber(String nhsNumber)
    {
        return patientRepository.findByNhsNumber(NhsNumberUtil.validateAndNormalise(nhsNumber));
    }
}
