package com.mediapp.mediappstaff.service;

public interface PasswordService
{
    /**
     * Generate a random password
     * @return The generated password
     */
    String generatePassword();

    /**
     * Hash and salt the password for security
     * @param password The password to hash and salt
     * @return The hashed and salted password
     */
    String hashAndSaltPassword(String password);
}