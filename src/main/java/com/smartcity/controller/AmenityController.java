package com.smartcity.controller;

import com.smartcity.dto.*;
import com.smartcity.service.AmenityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Amenity APIs", description = "Manage amenities")
@RestController
@RequestMapping("/api/amenities")
@RequiredArgsConstructor
public class AmenityController {

    private final AmenityService amenityService;

    @Operation(summary = "Get all amenities")
    @GetMapping
    public ResponseEntity<ApiResponse<List<AmenityDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(amenityService.getAllAmenities(), "Fetched")
        );
    }

    @Operation(summary = "Get amenity by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AmenityDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(amenityService.getAmenityById(id), "Fetched")
        );
    }

    @Operation(summary = "Create amenity")
    @PostMapping
    public ResponseEntity<ApiResponse<AmenityDTO>> create(@RequestBody AmenityDTO dto) {
        return ResponseEntity.ok(
                ApiResponse.success(amenityService.createAmenity(dto), "Created")
        );
    }

    @Operation(summary = "Update amenity")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AmenityDTO>> update(
            @PathVariable Long id,
            @RequestBody AmenityDTO dto) {

        return ResponseEntity.ok(
                ApiResponse.success(amenityService.updateAmenity(id, dto), "Updated")
        );
    }

    @Operation(summary = "Delete amenity")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        amenityService.deleteAmenity(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Deleted"));
    }

    // 🔥 ADMIN TEST
    @GetMapping("/admin/test")
    public String adminTest() {
        return "Admin access granted";
    }
}