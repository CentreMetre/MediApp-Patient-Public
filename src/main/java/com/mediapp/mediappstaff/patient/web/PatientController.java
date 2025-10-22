package com.mediapp.mediappstaff.patient.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
public class PatientController
{
    @GetMapping("/create")
    public String createPatientForm()
    {
        return "patient-create";
    }
}
