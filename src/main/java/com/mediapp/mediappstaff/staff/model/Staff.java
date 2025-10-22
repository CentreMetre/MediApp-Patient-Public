package com.mediapp.mediappstaff.staff.model;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.config.security.model.Permissions;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "staff")
public class Staff
{
    /**
     * The staff members unique ID.
     */
    @Id
    private String staffId;

    /**
     * The staff members first name.
     */
    @NotNull
    private String firstName;

    /**
     * The staff members last name.
     */
    @NotNull
    private String lastName;

    /**
     * The staff members account password. To be stored SECURELY ONLY!
     */
    @NotNull
    private String password;

    @Enumerated(EnumType.STRING)
    private DomainRole domainRole;

    /**
     * Security role: used for access control.
     */
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Permissions> permissions = new HashSet<>();

    public String getStaffId()
    {
        return staffId;
    }

    public void setStaffId(String staffId)
    {
        this.staffId = staffId;
    }

    public @NotNull String getFirstName()
    {
        return firstName;
    }

    public void setFirstName(@NotNull String firstName)
    {
        this.firstName = firstName;
    }

    public @NotNull String getLastName()
    {
        return lastName;
    }

    public void setLastName(@NotNull String lastName)
    {
        this.lastName = lastName;
    }

    public @NotNull String getPassword()
    {
        return password;
    }

    public void setPassword(@NotNull String password)
    {
        this.password = password;
    }

    public DomainRole getDomainRole()
    {
        return domainRole;
    }

    public void setDomainRole(DomainRole domainRole)
    {
        this.domainRole = domainRole;
    }

    public Set<Permissions> getPermissions()
    {
        return permissions;
    }

    public void setPermissions(Set<Permissions> securityRoles)
    {
        this.permissions = securityRoles;
    }
}
