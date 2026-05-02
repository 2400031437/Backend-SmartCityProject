package com.smartcity.controller;

import com.smartcity.dto.ApiResponse;
import com.smartcity.dto.InfrastructureDTO;
import com.smartcity.service.InfrastructureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/infrastructure")
@CrossOrigin(origins = "*")
public class InfrastructureController {

    @Autowired
    private InfrastructureService infrastructureService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<InfrastructureDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(infrastructureService.getAllInfrastructure(), "Fetched successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InfrastructureDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(infrastructureService.getInfrastructureById(id), "Fetched successfully"));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<InfrastructureDTO>> create(
            @RequestBody InfrastructureDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(infrastructureService.createInfrastructure(dto), "Infrastructure created"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<InfrastructureDTO>> update(
            @PathVariable Long id, @RequestBody InfrastructureDTO dto) {
        return ResponseEntity.ok(
                ApiResponse.success(infrastructureService.updateInfrastructure(id, dto), "Infrastructure updated"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        infrastructureService.deleteInfrastructure(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Infrastructure deleted"));
    }
}
