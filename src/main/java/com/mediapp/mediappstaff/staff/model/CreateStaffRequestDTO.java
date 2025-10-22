package com.mediapp.mediappstaff.staff.model;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.config.security.model.Permissions;

import java.util.Set;

public class CreateStaffRequestDTO
{
    private String firstName;

    private String lastName;

    private Set<Permissions> permissions;

    private DomainRole domainRole;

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

    public Set<Permissions> getPermissions()
    {
        return permissions;
    }

    public void setPermissions(Set<Permissions> permissions)
    {
        this.permissions = permissions;
    }

    public DomainRole getDomainRole()
    {
        return domainRole;
    }

    public void setDomainRole(DomainRole domainRole)
    {
        this.domainRole = domainRole;
    }
}
