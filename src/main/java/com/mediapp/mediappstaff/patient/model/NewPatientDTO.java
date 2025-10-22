package com.mediapp.mediappstaff.patient.model;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Id;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Holds only user created data to create a new patient.
 */
public class NewPatientDTO
{
    /**
     * The NHS number of the patient.
     */
    @Id
    private String nhsNumber;

    /**
     * The patient's first name
     */
    private String firstName;

    /**
     * The patient's last name
     */
    private String lastName;

    /**
     * The middle names of a patient if they have any. Empty if not.
     */
    private String middleNames;

    /**
     * The patient's date of birth
     */
    private LocalDate dateOfBirth;

    private Sex sex;

    private HomeAddress homeAddress;

    private String phoneNumber;

    private String emailAddress;

    @ElementCollection
    private Collection<String> roles;

    public String getNhsNumber()
    {
        return nhsNumber;
    }

    public void setNhsNumber(String nhsNumber)
    {
        this.nhsNumber = nhsNumber;
    }

    public Collection<String> getRoles()
    {
        return roles;
    }

    public void setRoles(Collection<String> roles)
    {
        this.roles = roles;
    }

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

    public String getMiddleNames()
    {
        return middleNames;
    }

    public void setMiddleNames(String middleNames)
    {
        this.middleNames = middleNames;
    }

    public LocalDate getDateOfBirth()
    {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth)
    {
        this.dateOfBirth = dateOfBirth;
    }

    public List<GrantedAuthority> getGrantedAuthority()
    {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role)) // Prefix "ROLE_" is standard in Spring Security
                .collect(Collectors.toList());
    }

    public Sex getSex()
    {
        return sex;
    }

    public void setSex(Sex sex)
    {
        this.sex = sex;
    }

    public HomeAddress getHomeAddress()
    {
        return homeAddress;
    }

    public void setHomeAddress(HomeAddress homeAddress)
    {
        this.homeAddress = homeAddress;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }

    public String getEmailAddress()
    {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress)
    {
        this.emailAddress = emailAddress;
    }
}
