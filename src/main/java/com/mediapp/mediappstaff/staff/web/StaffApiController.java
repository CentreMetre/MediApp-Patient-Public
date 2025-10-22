package com.mediapp.mediappstaff.staff.web;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.staff.model.CreateStaffRequestDTO;
import com.mediapp.mediappstaff.staff.model.CreatedStaffResponseDTO;
import com.mediapp.mediappstaff.staff.model.StaffNameResponse;
import com.mediapp.mediappstaff.staff.service.DefaultStaffService;
import com.mediapp.mediappstaff.staff.service.StaffService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffApiController
{
    private static final Logger logger = LoggerFactory.getLogger(StaffApiController.class);

    private final StaffService staffService;

    public StaffApiController(DefaultStaffService staffService)
    {
        this.staffService = staffService;
    }

    @GetMapping("/names")
    public ResponseEntity<List<StaffNameResponse>> getStaffNames(@RequestParam(required = false) DomainRole role, @RequestParam(required = false) String firstAndLastName)
    {
        logger.info("Fetching staff names with role: {} and query: {}", role, firstAndLastName);

        List<StaffNameResponse> staff = staffService.searchByNameAndDomainRoleUsingLevenshtein(role, firstAndLastName);

        return new ResponseEntity<>(staff, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<CreatedStaffResponseDTO> createStaff(CreateStaffRequestDTO createStaffReturnDTO)
    {
        CreatedStaffResponseDTO committedStaffDTO = staffService.createStaff(createStaffReturnDTO);

        return new ResponseEntity<>(committedStaffDTO, HttpStatus.CREATED);
    }
}

//implement getting day of appointment