package com.mediapp.mediappstaff.staff.model;

/**
 * Used for creating a new staff member.
 */
public class CreatedStaffResponseDTO
{
    private String staffId;

    private String firstName;

    private String lastName;

    /**
     * Plaintext password to return to the user.
     */
    private String plainTextPassword;

    public String getStaffId()
    {
        return staffId;
    }

    public void setStaffId(String staffId)
    {
        this.staffId = staffId;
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

    public String getPlainTextPassword()
    {
        return plainTextPassword;
    }

    public void setPlainTextPassword(String plainTextPassword)
    {
        this.plainTextPassword = plainTextPassword;
    }

    /**
     * Convert this DTO to a Staff object excluding the password.
     * @return
     */
    public Staff toStaff()
    {
        Staff staff = new Staff();
        staff.setStaffId(this.staffId);
        staff.setFirstName(this.firstName);
        staff.setLastName(this.lastName);
        return staff;
    }
}
