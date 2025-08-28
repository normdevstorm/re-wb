package com.normdevstorm.renting_platform.common.exception.custom;

public class CustomEntityNotFoundException extends RuntimeException {
    public CustomEntityNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public CustomEntityNotFoundException(String message) {
        super(message);
    }
}
