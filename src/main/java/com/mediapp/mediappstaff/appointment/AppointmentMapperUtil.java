package com.mediapp.mediappstaff.appointment;

import com.mediapp.mediappstaff.appointment.model.Appointment;
import com.mediapp.mediappstaff.appointment.model.AppointmentResponse;

public class AppointmentMapperUtil
{
    public static AppointmentResponse toAppointmentResponse(Appointment appointment)
    {
        AppointmentResponse response = new AppointmentResponse();
        response.setId(appointment.getId().toString());
        response.setDateTime(appointment.getDateTime());
        response.setStaffName(appointment.getStaffName());
        response.setLocation(appointment.getLocation());
        response.setTitle(appointment.getTitle());
        response.setDescription(appointment.getDescription());
        response.setStatus(appointment.getStatus().toString());
        response.setStaffId(appointment.getStaffId());
        return response;
    }
}
