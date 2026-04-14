package com.nitrotech.api.domain.role.exception;

import com.nitrotech.api.shared.exception.ConflictException;

public class RoleSlugAlreadyExistsException extends ConflictException {

    public RoleSlugAlreadyExistsException(String slug) {
        super("ROLE_SLUG_EXISTS", "Role with slug '" + slug + "' already exists");
    }
}
