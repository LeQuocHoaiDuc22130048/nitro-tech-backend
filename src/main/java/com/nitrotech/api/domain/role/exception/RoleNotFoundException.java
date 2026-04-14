package com.nitrotech.api.domain.role.exception;

import com.nitrotech.api.shared.exception.NotFoundException;

public class RoleNotFoundException extends NotFoundException {

    public RoleNotFoundException(Long id) {
        super("ROLE_NOT_FOUND", "Role with ID " + id + " not found");
    }

    public RoleNotFoundException(String slug) {
        super("ROLE_NOT_FOUND", "Role with slug '" + slug + "' not found");
    }
}
