package com.smartcity.service;

import com.smartcity.dto.InfrastructureDTO;
import java.util.List;

public interface InfrastructureService {
    List<InfrastructureDTO> getAllInfrastructure();
    InfrastructureDTO getInfrastructureById(Long id);
    InfrastructureDTO createInfrastructure(InfrastructureDTO dto);
    InfrastructureDTO updateInfrastructure(Long id, InfrastructureDTO dto);
    void deleteInfrastructure(Long id);
}
