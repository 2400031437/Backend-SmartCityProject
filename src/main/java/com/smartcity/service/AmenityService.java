package com.smartcity.service;

import com.smartcity.dto.AmenityDTO;
import java.util.List;

public interface AmenityService {

    List<AmenityDTO> getAllAmenities();

    AmenityDTO getAmenityById(Long id);

    AmenityDTO createAmenity(AmenityDTO dto);

    AmenityDTO updateAmenity(Long id, AmenityDTO dto);

    void deleteAmenity(Long id);
}