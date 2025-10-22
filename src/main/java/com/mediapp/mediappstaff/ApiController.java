package com.mediapp.mediappstaff;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.config.security.model.Permissions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController
{
    @GetMapping("/domain-roles")
    public DomainRole[] getDomainRoles()
    {
        return DomainRole.values();
    }

    @GetMapping("/permissions")
    public Permissions[] getPermissions()
    {
        return Permissions.values();
    }
}
