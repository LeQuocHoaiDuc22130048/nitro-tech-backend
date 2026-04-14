package com.nitrotech.api.application.permission.controller;

import com.nitrotech.api.domain.permission.dto.PermissionData;
import com.nitrotech.api.domain.permission.dto.PermissionGroupData;
import com.nitrotech.api.domain.permission.usecase.ListPermissionGroupsUseCase;
import com.nitrotech.api.domain.permission.usecase.ListPermissionsUseCase;
import com.nitrotech.api.shared.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
public class PermissionController {

    private final ListPermissionsUseCase listPermissionsUseCase;
    private final ListPermissionGroupsUseCase listPermissionGroupsUseCase;

    public PermissionController(ListPermissionsUseCase listPermissionsUseCase,
                                ListPermissionGroupsUseCase listPermissionGroupsUseCase) {
        this.listPermissionsUseCase = listPermissionsUseCase;
        this.listPermissionGroupsUseCase = listPermissionGroupsUseCase;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('role:view')")
    public ResponseEntity<ApiResponse<List<PermissionData>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(listPermissionsUseCase.execute()));
    }

    @GetMapping("/grouped")
    @PreAuthorize("hasAuthority('role:view')")
    public ResponseEntity<ApiResponse<List<PermissionGroupData>>> grouped() {
        return ResponseEntity.ok(ApiResponse.ok(listPermissionGroupsUseCase.execute()));
    }
}
