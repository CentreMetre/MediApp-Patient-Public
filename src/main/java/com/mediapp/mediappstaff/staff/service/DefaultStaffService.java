package com.mediapp.mediappstaff.staff.service;

import com.mediapp.mediappstaff.config.security.model.DomainRole;
import com.mediapp.mediappstaff.service.PasswordService;
import com.mediapp.mediappstaff.staff.model.CreateStaffRequestDTO;
import com.mediapp.mediappstaff.staff.model.CreatedStaffResponseDTO;
import com.mediapp.mediappstaff.staff.model.Staff;
import com.mediapp.mediappstaff.staff.model.StaffNameResponse;
import com.mediapp.mediappstaff.staff.repository.StaffRepository;
import com.mediapp.mediappstaff.staff.util.StaffMapperUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class DefaultStaffService implements StaffService
{
    private static final Logger logger = LoggerFactory.getLogger(DefaultStaffService.class);

    private final PasswordService passwordService;
    private final StaffRepository staffRepository;

    public DefaultStaffService(PasswordService passwordService, StaffRepository staffRepository)
    {
        this.passwordService = passwordService;
        this.staffRepository = staffRepository;
    }

    @Override
    public CreatedStaffResponseDTO createStaff(CreateStaffRequestDTO createStaffRequestDTO)
    {
        // Create a new staff member to commit to the database
        Staff staff = StaffMapperUtil.toStaff(createStaffRequestDTO);

        // Generate a random initial password for the user
        String generatedPassword = passwordService.generatePassword();

        CreatedStaffResponseDTO createStaffResponse = new CreatedStaffResponseDTO();

        // Set the plain text password in the DTO to return back to the user
        createStaffResponse.setPlainTextPassword(generatedPassword);

        // Hash and salt the password for committing to the database
        String hashedAndSaltedPassword = passwordService.hashAndSaltPassword(createStaffResponse.getPlainTextPassword());

        // Set the hashed and salted password in the staff object
        staff.setPassword(hashedAndSaltedPassword);

        // Generate a unique staff ID for the staff member using the first letter of the domain role, first name, and last name and a random 4 digit number
        String domainRoleInitial = staff.getDomainRole().name().substring(0, 1).toUpperCase();
        String firstNameInitial = staff.getFirstName().substring(0, 1).toUpperCase();
        String lastNameInitial = staff.getLastName().substring(0, 1).toUpperCase();

        Random random = new Random();
        int randomInt = random.nextInt(10000);
        String paddedNumber = String.format("%04d", randomInt); // pads the number to be 4 digits long, e.g. 0123 instead of 123

        String id = domainRoleInitial + firstNameInitial + lastNameInitial + paddedNumber;

        createStaffResponse.setStaffId(id);
        staff.setStaffId(id);

        staffRepository.save(staff);

        return createStaffResponse;
    }

    @Override
    public List<StaffNameResponse> searchByNameAndDomainRoleUsingLevenshtein(DomainRole role, String fullName)
    {
        if (fullName == null || fullName.isBlank())
        {
            return staffRepository.findByDomainRole(role).stream()
                    .map(StaffMapperUtil::toStaffNameResponse)
                    .toList();
        }


        String firstName = fullName.split(" ")[0];
        String lastName = fullName.split(" ")[1];

        logger.info("Fetching staff names with role: {}", role);
        return staffRepository.searchByFirstNameAndLastNameAndDomainRoleUsingLevenshtein(firstName, lastName, role).stream()
                .map(StaffMapperUtil::toStaffNameResponse)
                .toList();
    }
}
