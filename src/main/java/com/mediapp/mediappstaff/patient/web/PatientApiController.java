package com.mediapp.mediappstaff.patient.web;

import com.mediapp.mediappstaff.patient.model.NewPatientDTO;
import com.mediapp.mediappstaff.patient.model.Patient;
import com.mediapp.mediappstaff.patient.model.PatientPasswordDTO;
import com.mediapp.mediappstaff.patient.model.PatientResponseDTO;
import com.mediapp.mediappstaff.patient.service.PatientService;
import com.mediapp.mediappstaff.patient.util.PatientMapperUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientApiController
{
    private final PatientService patientService;

    public PatientApiController(PatientService patientService)
    {
        this.patientService = patientService;
    }

    @PostMapping("/create")
    public ResponseEntity<PatientPasswordDTO> createPatient(@RequestBody NewPatientDTO newPatientDTO)
    {
        PatientPasswordDTO committedPatientDTO = patientService.createPatient(newPatientDTO);

        return new ResponseEntity<>(committedPatientDTO, HttpStatus.CREATED);
    }

    /**
     * Search using query parameters in the url, at least one value must be provided.
     * Will throw an IllegalArgumentException if no parameters are provided.
     * @param firstName The first name of the patient. Optional.*
     * @param lastName The last name of the patient. Optional.*
     * @param dateOfBirth The date of birth of the patient. Optional.
     * @return A list of {@link PatientResponseDTO} objects that match the search criteria.
     * Returns an empty list if no patients are found.
     * @throws IllegalArgumentException if all parameters are null or blank.
     */
    @GetMapping("/search")
    public ResponseEntity<List<PatientResponseDTO>> searchPatients
    (
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) LocalDate dateOfBirth
    )
    {
        // Return OK even if no patients are found
        List<PatientResponseDTO> matchingPatients = patientService.searchPatients(firstName, lastName, dateOfBirth);


        return new ResponseEntity<>(matchingPatients, HttpStatus.OK);
    }

    /**
     * Get a patient by their NHS number.
     * @param nhsNumber The NHS number of the patient.
     * @return The patient with the given NHS number, or 404 if not found.
     */
    @GetMapping("/{nhsNumber}")
    public ResponseEntity<PatientResponseDTO> getPatient(@PathVariable String nhsNumber)
    {
        PatientResponseDTO patientDTO = patientService.getPatientByNhsNumber(nhsNumber);

        return new ResponseEntity<>(patientDTO, HttpStatus.OK);
    }
}
