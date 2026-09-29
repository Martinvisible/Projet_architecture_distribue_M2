package fr.univangers.mashup.model.utils;

import fr.univangers.mashup.model.exceptions.InputValidationException;

public final class PropertyValidator {
    private PropertyValidator() {}

    public static void validateLong(String propertyName,
                                    long value, int lowerValidLimit, int upperValidLimit)
            throws InputValidationException {

        if ( (value < lowerValidLimit) || (value > upperValidLimit) ) {
            throw new InputValidationException("Invalid " + propertyName +
                    " value (it must be greater than " + lowerValidLimit +
                    " and lower than " + upperValidLimit + "): " + value);
        }
    }

    public static void validateMandatoryString(String propertyName,
                                               String stringValue) throws InputValidationException {
        if ( (stringValue == null) || (stringValue.trim().length() == 0) ) {
            throw new InputValidationException("Invalid " + propertyName +
                    " value (it cannot be null neither empty): " +
                    stringValue);
        }
    }

    public static void validateDouble(String propertyName,
                                      double doubleValue, double lowerValidLimit, double upperValidLimit)
            throws InputValidationException {

        if (!Double.isFinite(doubleValue) ||
                (doubleValue < lowerValidLimit) ||
                (doubleValue > upperValidLimit)) {
            throw new InputValidationException("Invalid " + propertyName +
                    " value (it must be gtrater than " + lowerValidLimit +
                    " and lower than " + upperValidLimit + "): " +
                    doubleValue);
        }

    }
}
