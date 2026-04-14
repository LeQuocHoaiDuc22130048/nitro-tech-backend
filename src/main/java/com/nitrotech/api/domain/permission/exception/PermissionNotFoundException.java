package com.nitrotech.api.domain.permission.exception;

import com.nitrotech.api.shared.exception.NotFoundException;

public class PermissionNotFoundException extends NotFoundException {

    public PermissionNotFoundException(Long id) {
        super("PERMISSION_NOT_FOUND", "Permission with ID " + id + " not found");
    }
}
