package com.smartcity.repository;

import com.smartcity.entity.Infrastructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InfrastructureRepository extends JpaRepository<Infrastructure, Long> {

    List<Infrastructure> findByInfraCondition(Infrastructure.InfraCondition infraCondition);

    List<Infrastructure> findByNameContainingIgnoreCase(String name);

    List<Infrastructure> findByType(String type);
}