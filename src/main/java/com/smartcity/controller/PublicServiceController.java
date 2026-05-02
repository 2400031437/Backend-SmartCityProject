package com.smartcity.controller;

import com.smartcity.dto.ApiResponse;
import com.smartcity.dto.PublicServiceDTO;
import com.smartcity.service.PublicServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*")
public class PublicServiceController {

    @Autowired
    private PublicServiceService publicServiceService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PublicServiceDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(publicServiceService.getAllServices(), "Fetched successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PublicServiceDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(publicServiceService.getServiceById(id), "Fetched successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<PublicServiceDTO>>> search(
            @RequestParam String keyword) {
        return ResponseEntity.ok(
                ApiResponse.success(publicServiceService.searchServices(keyword), "Search results"));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PublicServiceDTO>> create(
            @RequestBody PublicServiceDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(publicServiceService.createService(dto), "Service created"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PublicServiceDTO>> update(
            @PathVariable Long id, @RequestBody PublicServiceDTO dto) {
        return ResponseEntity.ok(
                ApiResponse.success(publicServiceService.updateService(id, dto), "Service updated"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        publicServiceService.deleteService(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Service deleted"));
    }
}
