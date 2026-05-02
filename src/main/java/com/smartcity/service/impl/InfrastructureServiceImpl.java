package com.smartcity.service.impl;

import com.smartcity.dto.InfrastructureDTO;
import com.smartcity.entity.Infrastructure;
import com.smartcity.exception.ResourceNotFoundException;
import com.smartcity.repository.InfrastructureRepository;
import com.smartcity.service.InfrastructureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InfrastructureServiceImpl implements InfrastructureService {

    @Autowired
    private InfrastructureRepository infrastructureRepository;

    @Override
    public List<InfrastructureDTO> getAllInfrastructure() {
        return infrastructureRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public InfrastructureDTO getInfrastructureById(Long id) {
        return toDTO(infrastructureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Infrastructure not found: " + id)));
    }

    @Override
    public InfrastructureDTO createInfrastructure(InfrastructureDTO dto) {
        return toDTO(infrastructureRepository.save(toEntity(dto)));
    }

    @Override
    public InfrastructureDTO updateInfrastructure(Long id, InfrastructureDTO dto) {
        Infrastructure existing = infrastructureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Infrastructure not found: " + id));

        existing.setName(dto.getName());
        existing.setType(dto.getType());
        existing.setLocation(dto.getLocation());
        existing.setDetails(dto.getDetails());

        if (dto.getCondition() != null)
            existing.setInfraCondition(
                    Infrastructure.InfraCondition.valueOf(dto.getCondition().toUpperCase())
            );

        if (dto.getLastInspected() != null && !dto.getLastInspected().isEmpty())
            existing.setLastInspected(LocalDate.parse(dto.getLastInspected()));

        return toDTO(infrastructureRepository.save(existing));
    }

    @Override
    public void deleteInfrastructure(Long id) {
        infrastructureRepository.delete(
                infrastructureRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Infrastructure not found: " + id)));
    }

    private InfrastructureDTO toDTO(Infrastructure i) {
        return InfrastructureDTO.builder()
                .id(i.getId()).name(i.getName()).type(i.getType()).location(i.getLocation())
                .condition(i.getInfraCondition() != null ? i.getInfraCondition().name().toLowerCase() : "good")
                .lastInspected(i.getLastInspected() != null ? i.getLastInspected().toString() : null)
                .details(i.getDetails()).build();
    }

    private Infrastructure toEntity(InfrastructureDTO dto) {
        Infrastructure i = new Infrastructure();

        i.setName(dto.getName());
        i.setType(dto.getType());
        i.setLocation(dto.getLocation());
        i.setDetails(dto.getDetails());

        if (dto.getCondition() != null)
            i.setInfraCondition(
                Infrastructure.InfraCondition.valueOf(dto.getCondition().toUpperCase())
            );

        if (dto.getLastInspected() != null && !dto.getLastInspected().isEmpty())
            i.setLastInspected(LocalDate.parse(dto.getLastInspected()));

        return i;
    }
}
