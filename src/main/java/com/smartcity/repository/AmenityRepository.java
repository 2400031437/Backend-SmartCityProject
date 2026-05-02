package com.smartcity.repository;

import com.smartcity.entity.Amenity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;   

public interface AmenityRepository extends JpaRepository<Amenity, Long> {

    List<Amenity> findByNameContainingIgnoreCase(String name);  // ✅ ADD THIS
}