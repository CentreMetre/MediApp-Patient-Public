package com.mediapp.mediappstaff.staff.repository;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.staff.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String>
{
    List<Staff> findByDomainRole(DomainRole domainRole);

    @Query(value = """
        SELECT * FROM staff
        WHERE (
            levenshtein(LOWER(first_name), LOWER(:firstName)) <= 4
            OR levenshtein(LOWER(last_name), LOWER(:lastName)) <= 4
        )
        AND domain_role = :#{#domainRole.name()}
        """, nativeQuery = true) // native query needed for levenshtein to work
    List<Staff> searchByFirstNameAndLastNameAndDomainRoleUsingLevenshtein(@Param("firstName") String firstName, @Param("lastName") String lastName, @Param("domainRole") DomainRole domainRole);
}
