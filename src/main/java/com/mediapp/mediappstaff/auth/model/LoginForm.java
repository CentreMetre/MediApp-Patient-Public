package com.mediapp.mediappstaff.auth.model;

/**
 * A simple model class representing a login form for staff members.
 */
public class LoginForm
{
    private String id;
    private String password;

    public String getId()
    {
        return id;
    }

    public void setId(String id)
    {
        this.id = id;
    }

    public String getPassword()
    {
        return password;
    }

    public void setPassword(String password)
    {
        this.password = password;
    }
}
