package com.smartcity.service;

import com.smartcity.dto.IssueDTO;
import java.util.List;

public interface IssueService {
    List<IssueDTO> getAllIssues();
    IssueDTO getIssueById(Long id);
    IssueDTO createIssue(IssueDTO dto);
    IssueDTO updateIssueStatus(Long id, String status);
    void deleteIssue(Long id);
}
