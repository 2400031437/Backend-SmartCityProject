package com.smartcity.controller;

import com.smartcity.dto.ApiResponse;
import com.smartcity.dto.IssueDTO;
import com.smartcity.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/issues")
@CrossOrigin(origins = "*")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<IssueDTO>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.success(issueService.getAllIssues(), "Fetched successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<IssueDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success(issueService.getIssueById(id), "Fetched successfully"));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<IssueDTO>> create(@RequestBody IssueDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(issueService.createIssue(dto), "Issue reported successfully"));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<IssueDTO>> updateStatus(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(
                ApiResponse.success(issueService.updateIssueStatus(id, body.get("status")), "Status updated"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        issueService.deleteIssue(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Issue deleted"));
    }
}
