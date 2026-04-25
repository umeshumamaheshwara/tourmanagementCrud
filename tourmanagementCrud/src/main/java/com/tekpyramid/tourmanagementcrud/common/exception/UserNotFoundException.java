package com.tekpyramid.tourmanagementcrud.common.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String idIsNotFound) {

        super(idIsNotFound);

    }
}
