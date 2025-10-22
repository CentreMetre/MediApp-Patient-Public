package com.mediapp.mediappstaff.staff.util;

import com.mediapp.mediappstaff.staff.model.CreateStaffRequestDTO;
import com.mediapp.mediappstaff.staff.model.Staff;
import com.mediapp.mediappstaff.staff.model.StaffNameResponse;

public class StaffMapperUtil
{
    public static StaffNameResponse toStaffNameResponse(Staff staff)
    {
        StaffNameResponse staffNameResponse = new StaffNameResponse();
        staffNameResponse.setStaffId(staff.getStaffId());
        staffNameResponse.setFirstName(staff.getFirstName());
        staffNameResponse.setLastName(staff.getLastName());
        return staffNameResponse;
    }

    public static Staff toStaff(CreateStaffRequestDTO createStaffRequestDTO)
    {
        Staff staff = new Staff();
        staff.setFirstName(createStaffRequestDTO.getFirstName());
        staff.setLastName(createStaffRequestDTO.getLastName());
        staff.setDomainRole(createStaffRequestDTO.getDomainRole());
        staff.setPermissions(createStaffRequestDTO.getPermissions());
        return staff;
    }

}
