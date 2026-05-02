package com.smartcity.service.impl;

import com.smartcity.dto.PublicServiceDTO;
import com.smartcity.entity.PublicService;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.PublicServiceRepository;
import com.smartcity.service.PublicServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PublicServiceServiceImpl implements PublicServiceService {

    @Autowired
    private PublicServiceRepository publicServiceRepository;

    @Override
    public List<PublicServiceDTO> getAllServices() {
        return publicServiceRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public PublicServiceDTO getServiceById(Long id) {
        return toDTO(publicServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found: " + id)));
    }

    @Override
    public PublicServiceDTO createService(PublicServiceDTO dto) {
        return toDTO(publicServiceRepository.save(toEntity(dto)));
    }

    @Override
    public PublicServiceDTO updateService(Long id, PublicServiceDTO dto) {
        PublicService existing = publicServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found: " + id));
        existing.setName(dto.getName());
        existing.setCategory(dto.getCategory());
        existing.setDescription(dto.getDescription());
        existing.setContact(dto.getContact());
        existing.setOperatingHours(dto.getOperatingHours());
        if (dto.getStatus() != null)
            existing.setStatus(PublicService.Status.valueOf(dto.getStatus().toUpperCase()));
        return toDTO(publicServiceRepository.save(existing));
    }

    @Override
    public void deleteService(Long id) {
        publicServiceRepository.delete(
                publicServiceRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Service not found: " + id)));
    }

    @Override
    public List<PublicServiceDTO> searchServices(String keyword) {
        return publicServiceRepository.findByNameContainingIgnoreCase(keyword)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    private PublicServiceDTO toDTO(PublicService s) {
        return PublicServiceDTO.builder()
                .id(s.getId()).name(s.getName()).category(s.getCategory())
                .description(s.getDescription()).contact(s.getContact())
                .operatingHours(s.getOperatingHours())
                .status(s.getStatus() != null ? s.getStatus().name().toLowerCase() : "operational")
                .build();
    }

    private PublicService toEntity(PublicServiceDTO dto) {
        PublicService s = new PublicService();
        s.setName(dto.getName()); s.setCategory(dto.getCategory());
        s.setDescription(dto.getDescription()); s.setContact(dto.getContact());
        s.setOperatingHours(dto.getOperatingHours());
        if (dto.getStatus() != null)
            s.setStatus(PublicService.Status.valueOf(dto.getStatus().toUpperCase()));
        return s;
    }
}
