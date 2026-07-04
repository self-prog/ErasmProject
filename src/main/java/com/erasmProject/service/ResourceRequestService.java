package com.erasmProject.service;

import java.util.List;

import com.erasmProject.dto.ResourceRequestDTO;

public interface ResourceRequestService {

    ResourceRequestDTO saveResourceRequest(ResourceRequestDTO resourceRequestDTO);

    ResourceRequestDTO updateResourceRequest(Integer requestId, ResourceRequestDTO resourceRequestDTO);

    void deleteResourceRequest(Integer requestId);

    ResourceRequestDTO getResourceRequestById(Integer requestId);

    List<ResourceRequestDTO> getAllResourceRequests();

}