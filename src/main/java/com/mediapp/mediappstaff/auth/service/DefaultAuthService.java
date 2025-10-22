package com.mediapp.mediappstaff.auth.service;

import com.mediapp.mediappstaff.config.PatientDataSourceConfig;
import com.mediapp.mediappstaff.staff.model.Staff;
import com.mediapp.mediappstaff.staff.repository.StaffRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class DefaultAuthService implements UserDetailsService
{
    private static final Logger logger = LoggerFactory.getLogger(DefaultAuthService.class);

    private final StaffRepository staffRepository;

    public DefaultAuthService(StaffRepository staffRepository)
    {
        this.staffRepository = staffRepository;
    }

    public UserDetails loadUserByUsername(String staffId) throws UsernameNotFoundException
    {
//        logger.info("In DefaultAuthService with staffID: " +  staffId);

        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new UsernameNotFoundException("Staff with staff id not found: " + staffId));


        Set<GrantedAuthority> authorities = staff.getPermissions().stream()
            .map(permission -> new SimpleGrantedAuthority(permission.name()))
            .collect(Collectors.toSet());

        return User.builder()
                .username(staff.getStaffId())
                .password(staff.getPassword())
                .authorities(authorities).build();
    }
}
