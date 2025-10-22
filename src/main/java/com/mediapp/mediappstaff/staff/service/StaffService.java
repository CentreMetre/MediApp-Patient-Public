package com.mediapp.mediappstaff.staff.service;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.staff.model.CreateStaffRequestDTO;
import com.mediapp.mediappstaff.staff.model.CreatedStaffResponseDTO;
import com.mediapp.mediappstaff.staff.model.StaffNameResponse;

import java.util.List;

public interface StaffService
{
    CreatedStaffResponseDTO createStaff(CreateStaffRequestDTO createStaffRequestDTO);

    List<StaffNameResponse> searchByNameAndDomainRoleUsingLevenshtein(DomainRole role, String firstAndLastName);
}


// implement getting sstaff by role, decide if using domain role enum