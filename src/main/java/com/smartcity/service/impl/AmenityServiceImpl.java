package com.smartcity.service.impl;

import com.smartcity.dto.AmenityDTO;
import com.smartcity.entity.Amenity;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.AmenityRepository;
import com.smartcity.service.AmenityService;

import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AmenityServiceImpl implements AmenityService {

    private final AmenityRepository amenityRepository;
    private final ModelMapper modelMapper;

    // 🔁 ENTITY → DTO
    private AmenityDTO convertToDTO(Amenity amenity) {
        return modelMapper.map(amenity, AmenityDTO.class);
    }

    // 🔁 DTO → ENTITY
    private Amenity convertToEntity(AmenityDTO dto) {
        return modelMapper.map(dto, Amenity.class);
    }

    @Override
    public List<AmenityDTO> getAllAmenities() {
        return amenityRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    public AmenityDTO getAmenityById(Long id) {
        Amenity amenity = amenityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));
        return convertToDTO(amenity);
    }

    @Override
    public AmenityDTO createAmenity(AmenityDTO dto) {
        Amenity amenity = convertToEntity(dto);
        Amenity saved = amenityRepository.save(amenity);
        return convertToDTO(saved);
    }

    @Override
    public AmenityDTO updateAmenity(Long id, AmenityDTO dto) {
        Amenity existing = amenityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));

        // update fields manually (important!)
        existing.setName(dto.getName());
        existing.setCategory(dto.getCategory());
        existing.setDescription(dto.getDescription());
        existing.setAddress(dto.getAddress());
        existing.setRating(dto.getRating());
        existing.setAccessible(dto.getAccessible());

        Amenity updated = amenityRepository.save(existing);
        return convertToDTO(updated);
    }

    @Override
    public void deleteAmenity(Long id) {
        Amenity existing = amenityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));

        amenityRepository.delete(existing);
    }
}