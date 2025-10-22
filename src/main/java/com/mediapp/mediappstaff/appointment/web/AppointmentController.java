package com.mediapp.mediappstaff.appointment.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointments")
public class AppointmentController
{
    @GetMapping("/create")
    public String createAppointmentForm()
    {
        return "appointment-create";
    }

    @GetMapping("/view")
    public String rescheduleAppointmentForm()
    {
        return "appointments-view";
    }
}
