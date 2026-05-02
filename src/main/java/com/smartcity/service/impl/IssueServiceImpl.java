package com.smartcity.service.impl;

import com.smartcity.dto.IssueDTO;
import com.smartcity.entity.Issue;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.IssueRepository;
import com.smartcity.service.IssueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    @Override
    public List<IssueDTO> getAllIssues() {
        return issueRepository.findAllByOrderByCreatedAtDesc()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public IssueDTO getIssueById(Long id) {
        return toDTO(issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + id)));
    }

    @Override
    public IssueDTO createIssue(IssueDTO dto) {
        Issue issue = new Issue();

        issue.setType(dto.getType());
        issue.setTitle(dto.getTitle());
        issue.setLocation(dto.getLocation());
        issue.setDescription(dto.getDescription());
        issue.setReportedBy(dto.getReportedBy());

        // ✅ FIXED
        issue.setIssueStatus(Issue.IssueStatus.PENDING);

        return toDTO(issueRepository.save(issue));
    }

    @Override
    public IssueDTO updateIssueStatus(Long id, String status) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + id));

        String normalized = status.toUpperCase().replace("-", "_");

        try {
            // ✅ FIXED
            issue.setIssueStatus(Issue.IssueStatus.valueOf(normalized));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status value: " + status);
        }

        return toDTO(issueRepository.save(issue));
    }

    @Override
    public void deleteIssue(Long id) {
        issueRepository.delete(issueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Issue not found: " + id)));
    }

    private IssueDTO toDTO(Issue i) {
        return IssueDTO.builder()
                .id(i.getId())
                .type(i.getType())
                .title(i.getTitle())
                .location(i.getLocation())
                .description(i.getDescription())
                .reportedBy(i.getReportedBy())

                // ✅ FIXED
                .status(i.getIssueStatus() != null
                        ? i.getIssueStatus().name().toLowerCase().replace("_", "-")
                        : "pending")

                .date(i.getCreatedAt() != null
                        ? i.getCreatedAt().toLocalDate().toString()
                        : null)
                .build();
    }
}