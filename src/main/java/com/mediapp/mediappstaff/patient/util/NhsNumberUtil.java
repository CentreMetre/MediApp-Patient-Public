package com.mediapp.mediappstaff.patient.util;


public class NhsNumberUtil
{
    /**
     * Normalises an NHS number by removing any whitespace or non digit characters
     * from the normal format (485 777 3456 into 4857773456)
     * @param nhsNumber The NHS number to normalise
     * @return The normalised NHS number
     * @throws IllegalArgumentException If the input is null or blank.
     */
    public static String normaliseNhsNumber(String nhsNumber)
    {
        if (nhsNumber == null || nhsNumber.isBlank())
        {
            throw new IllegalArgumentException("NHS number cannot be empty.");
        }
        //Regex finds all non digit characters ("\\D" represents all non digit characters), and replaces them with "" (an empty string)
        return nhsNumber.replaceAll("\\D", "");
    }

    /**
     * Formats an NHS number into the proper format of "123 456 7890".
     * @param nhsNumber The NHS number to format.
     * @return The formatted NHS number in the format of "123 456 7890".
     */
    public static String formatNhsNumberIntoCommonFormat(String nhsNumber)
    {
        // Normalise the NHS number first.
        // Shouldn't be needed since the NHS number should be normalised from the DB,
        // or by the user of this method before calling this method.
        String cleaned = normaliseNhsNumber(nhsNumber);

        // Regex finds the first 3 digits, then the next 3 digits, then the last 4 digits and puts them into a string
        String formatted = cleaned.replaceAll("(\\d{3})(\\d{3})(\\d{4})", "$1 $2 $3").trim();
        return formatted;
    }

    /**
     * Expects a normalised NHS number which can be created via {@link #normaliseNhsNumber(String)}.
     * Checks if the NHS number is valid by checking if it is 10 digits long.
     * @param nhsNumber The NHs number to validate.
     * @throws IllegalArgumentException if the NHS number is not valid with the reason why.
     */
    private static void validateNormalisedNhsNumberLength(String nhsNumber)
    {

        if (nhsNumber == null || nhsNumber.isBlank())
        {
            throw new IllegalArgumentException("NHS number cannot be empty.");
        }

        if (nhsNumber.length() != 10)
        {
            throw new IllegalArgumentException("Invalid NHS number: " + nhsNumber +
                    " is not 10 digits long. Please try again.");
        }
    }

    /**
     * Normalises and validates an NHS number.
     * Essentially a wrapper method for {@link #normaliseNhsNumber(String)} and {@link #validateNormalisedNhsNumberLength(String)}.
     * @param nhsNumber The NHS number to validate.
     * @return A normalised NHS number in the format of 4857773456.
     * @throws IllegalArgumentException If the length is not 10,
     * or if the value is blank or null,
     * or if the checksum is incorrect.
     */
    public static String validateAndNormalise(String nhsNumber)
    {
        String normalNhsNumber = normaliseNhsNumber(nhsNumber);

        validateNormalisedNhsNumberLength(normalNhsNumber);

        validateChecksumNhsNumber(normalNhsNumber);

        return normalNhsNumber;
    }

    private static void validateChecksumNhsNumber(String nhsNumber)
    {
        // Check if it is null or not 10 digits long
        if (nhsNumber == null || !nhsNumber.matches("\\d{10}"))
        {
        throw new IllegalArgumentException("Invalid NHS Number: Must be exactly 10 digits.");
        }

        // Check the checksum
        int sum = 0;
        for (int i = 0; i < 9; i++)
        {
            int digit = Character.getNumericValue(nhsNumber.charAt(i));
            int weight = 10 - i;
            sum += digit * weight;
        }

        int remainder = sum % 11;
        int checkDigit = 11 - remainder;

        if (checkDigit == 11)
        {
            checkDigit = 0;
        }

        if (checkDigit == 10 || checkDigit != Character.getNumericValue(nhsNumber.charAt(9))) {
            throw new IllegalArgumentException("Invalid NHS Number: Checksum verification failed. Please check the number and try again.");
        }
    }
}
