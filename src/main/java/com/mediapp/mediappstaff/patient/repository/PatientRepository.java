package com.mediapp.mediappstaff.patient.repository;

import com.mediapp.mediappstaff.patient.model.Patient;
import com.mediapp.mediappstaff.patient.model.PatientResponseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, String>
{
    /**
     * This method retrieves a patient with the given NHS number.
     * @param nhsNumber The NHS number of the patient to find.
     * @return The patient with the given NHS number.
     */
    Patient findByNhsNumber(String nhsNumber);

    /**
     * Method to search for patients given the following optional parameters.
     * At least one parameter is required, will return no results otherwise.
     * Uses levenshtein distance to find similar names.
     *
     * @param dateOfBirth The date of birth of the patient to search for.
     * @param firstName The first name of the patient to search for.
     * @param lastName  The last name of the patient to search for.
     * @return A list of patients with similar names. Returns nothing if no parameters are filled out.
     */
    @Query(value = "SELECT * FROM patients p WHERE " +
            "(:dateOfBirth IS NULL OR p.date_of_birth = :dateOfBirth) AND " +
            "(:lastName IS NULL OR levenshtein(LOWER(p.last_name), LOWER(:lastName)) < 3) AND " +
            "(:firstName IS NULL OR levenshtein(LOWER(p.first_name), LOWER(:firstName)) < 3) AND " +
            "(:dateOfBirth IS NOT NULL OR :lastName IS NOT NULL OR :firstName IS NOT NULL)",
            nativeQuery = true)//native query needed for levenshtein to work
    // Done in the order of DOB, Lastname, Firstname, for better search efficiency. (not sure if the order i do it in will be the order executed in)
    //pg_trgm extension must be in the database for this to work. CREATE EXTENSION IF NOT EXISTS pg_trgm;
    List<Patient> findSimilarPatients(@Param("firstName") String firstName,
                                      @Param("lastName") String lastName,
                                      @Param("dateOfBirth") LocalDate dateOfBirth);

    /**
     * Returns a list of patients with the given date of birth.
     * @param dateOfBirth {@link LocalDate} object containing the date of birth to search for patients with.
     * @return A list of patients with that date of birth.
     */
    List<Patient> findByDateOfBirth(LocalDate dateOfBirth);

    /**
     * Checks if a patient with the given NHS number exists in the database.
     * @param nhsNumber The NHS number to check.
     * @return true if a patient with the given NHS number exists, false if they don't exist.
     */
    boolean existsByNhsNumber(String nhsNumber);
}
