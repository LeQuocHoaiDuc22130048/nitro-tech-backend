package com.nitrotech.api.application.role.controller;

import com.nitrotech.api.application.role.request.AssignPermissionsRequest;
import com.nitrotech.api.application.role.request.CreateRoleRequest;
import com.nitrotech.api.application.role.request.UpdateRoleRequest;
import com.nitrotech.api.domain.role.dto.AssignPermissionsCommand;
import com.nitrotech.api.domain.role.dto.CreateRoleCommand;
import com.nitrotech.api.domain.role.dto.RoleData;
import com.nitrotech.api.domain.role.dto.RoleWithPermissionsData;
import com.nitrotech.api.domain.role.dto.UpdateRoleCommand;
import com.nitrotech.api.domain.role.usecase.AssignPermissionsUseCase;
import com.nitrotech.api.domain.role.usecase.CreateRoleUseCase;
import com.nitrotech.api.domain.role.usecase.DeleteRoleUseCase;
import com.nitrotech.api.domain.role.usecase.GetRoleWithPermissionsUseCase;
import com.nitrotech.api.domain.role.usecase.ListRolesUseCase;
import com.nitrotech.api.domain.role.usecase.UpdateRoleUseCase;
import com.nitrotech.api.shared.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final CreateRoleUseCase createRoleUseCase;
    private final UpdateRoleUseCase updateRoleUseCase;
    private final DeleteRoleUseCase deleteRoleUseCase;
    private final GetRoleWithPermissionsUseCase getRoleWithPermissionsUseCase;
    private final ListRolesUseCase listRolesUseCase;
    private final AssignPermissionsUseCase assignPermissionsUseCase;

    public RoleController(CreateRoleUseCase createRoleUseCase, UpdateRoleUseCase updateRoleUseCase,
                          DeleteRoleUseCase deleteRoleUseCase,
                          GetRoleWithPermissionsUseCase getRoleWithPermissionsUseCase,
                          ListRolesUseCase listRolesUseCase, AssignPermissionsUseCase assignPermissionsUseCase) {
        this.createRoleUseCase = createRoleUseCase;
        this.updateRoleUseCase = updateRoleUseCase;
        this.deleteRoleUseCase = deleteRoleUseCase;
        this.getRoleWithPermissionsUseCase = getRoleWithPermissionsUseCase;
        this.listRolesUseCase = listRolesUseCase;
        this.assignPermissionsUseCase = assignPermissionsUseCase;
    }

    @GetMapping
    @PreAuthorize("hasAuthority('role:view')")
    public ResponseEntity<ApiResponse<List<RoleData>>> list() {
        return ResponseEntity.ok(ApiResponse.ok(listRolesUseCase.execute()));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('role:view')")
    public ResponseEntity<ApiResponse<RoleWithPermissionsData>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(getRoleWithPermissionsUseCase.execute(id)));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('role:manage')")
    public ResponseEntity<ApiResponse<RoleData>> create(@Valid @RequestBody CreateRoleRequest request) {
        RoleData role = createRoleUseCase.execute(
                new CreateRoleCommand(request.name(), request.slug(), request.description()));
        return ResponseEntity.status(201).body(ApiResponse.created(role));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('role:manage')")
    public ResponseEntity<ApiResponse<RoleData>> update(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateRoleRequest request) {
        RoleData role = updateRoleUseCase.execute(
                new UpdateRoleCommand(id, request.name(), request.description(), request.active()));
        return ResponseEntity.ok(ApiResponse.ok(role));
    }

    @PutMapping("/{id}/permissions")
    @PreAuthorize("hasAuthority('role:manage')")
    public ResponseEntity<ApiResponse<RoleWithPermissionsData>> assignPermissions(
            @PathVariable Long id,
            @Valid @RequestBody AssignPermissionsRequest request) {
        assignPermissionsUseCase.execute(new AssignPermissionsCommand(id, request.permissionIds()));
        return ResponseEntity.ok(ApiResponse.ok(getRoleWithPermissionsUseCase.execute(id)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('role:manage')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteRoleUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
