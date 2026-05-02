package com.smartcity.repository;

import com.smartcity.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByIssueStatus(Issue.IssueStatus issueStatus);

    List<Issue> findByType(String type);

    List<Issue> findAllByOrderByCreatedAtDesc();
}