package com.microservice.hotelservice.Hotelservice.exceptions;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resourceName, String resourceField, String resourceFieldIdentifier) {
        super(String.format("%s not found for %s : %s ", resourceName, resourceField, resourceFieldIdentifier));
    }

}
