package com.mediapp.mediappstaff.patient.model;

import com.mediapp.mediappstaff.patient.util.NhsNumberUtil;

import java.time.LocalDate;

/**
 * A DTO to return a {@link Patient} without any unsafe info, e.g. the salted and hashed password.
 */
public class PatientResponseDTO
{
    /**
     * The NHS number of the patient formatted using {@link NhsNumberUtil#normaliseNhsNumber(String)}.
     */
    private String nhsNumber;

    private String firstName;

    private String lastName;

    private String middleNames;

    private LocalDate dateOfBirth;

    private String homeAddress;

    private String phoneNumber;

    private String emailAddress;

    private Sex sex;

    public String getNhsNumber()
    {
        return nhsNumber;
    }

    public String getFirstName()
    {
        return firstName;
    }

    public String getLastName()
    {
        return lastName;
    }

    public String getMiddleNames()
    {
        return middleNames;
    }

    public LocalDate getDateOfBirth()
    {
        return dateOfBirth;
    }

    public String getHomeAddress()
    {
        return homeAddress;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public String getEmailAddress()
    {
        return emailAddress;
    }

    public void setNhsNumber(String nhsNumber)
    {
        this.nhsNumber = nhsNumber;
    }

    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    public void setMiddleNames(String middleNames)
    {
        this.middleNames = middleNames;
    }

    public void setDateOfBirth(LocalDate dateOfBirth)
    {
        this.dateOfBirth = dateOfBirth;
    }

    public void setHomeAddress(String homeAddress)
    {
        this.homeAddress = homeAddress;
    }

    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }

    public void setEmailAddress(String emailAddress)
    {
        this.emailAddress = emailAddress;
    }

    public Sex getSex()
    {
        return sex;
    }

    public void setSex(Sex sex)
    {
        this.sex = sex;
    }
}
