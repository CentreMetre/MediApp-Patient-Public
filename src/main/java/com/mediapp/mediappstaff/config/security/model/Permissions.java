package com.mediapp.mediappstaff.config.security.model;

/**
 * Enum representing permissions granted to users, including staff and patients.
 * Permission checks should still enforce appropriate data access restrictions,
 * for example, ensuring a patient can only view their own appointments.
 */
public enum Permissions
{
    //Creation
    CAN_CREATE_APPOINTMENTS,
    CAN_CREATE_PATIENTS,
    CAN_CREATE_STAFF,

    //Reading
    CAN_READ_APPOINTMENTS,
    CAN_READ_PATIENTS,
    CAN_READ_STAFF,

    //Updating
    CAN_UPDATE_APPOINTMENTS,
    CAN_UPDATE_PATIENTS,
    CAN_UPDATE_STAFF,

    //Soft Deleting
    CAN_SOFT_DELETE_PATIENTS,
    CAN_SOFT_DELETE_STAFF
}
