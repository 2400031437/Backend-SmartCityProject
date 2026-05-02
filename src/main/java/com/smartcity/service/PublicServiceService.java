package com.smartcity.service;

import com.smartcity.dto.PublicServiceDTO;
import java.util.List;

public interface PublicServiceService {
    List<PublicServiceDTO> getAllServices();
    PublicServiceDTO getServiceById(Long id);
    PublicServiceDTO createService(PublicServiceDTO dto);
    PublicServiceDTO updateService(Long id, PublicServiceDTO dto);
    void deleteService(Long id);
    List<PublicServiceDTO> searchServices(String keyword);
}
