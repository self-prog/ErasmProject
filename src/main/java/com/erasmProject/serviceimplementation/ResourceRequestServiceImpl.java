package com.erasmProject.serviceimplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasmProject.dto.ResourceRequestDTO;
import com.erasmProject.entity.ResourceRequest;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.ResourceRequestMapper;
import com.erasmProject.repository.ResourceRequestRepository;
import com.erasmProject.service.ResourceRequestService;

@Service
public class ResourceRequestServiceImpl implements ResourceRequestService {
	private static final Logger logger =
	        LoggerFactory.getLogger(ResourceRequestServiceImpl.class);

    @Autowired
    private ResourceRequestRepository resourceRequestRepository;

    @Autowired
    private ResourceRequestMapper resourceRequestMapper;

    @Override
    public ResourceRequestDTO saveResourceRequest(ResourceRequestDTO resourceRequestDTO) {
    	logger.info("Creating resource request.");

        ResourceRequest request = resourceRequestMapper.toEntity(resourceRequestDTO);
        ResourceRequest savedRequest = resourceRequestRepository.save(request);
        logger.info("Resource request created successfully.");

        return resourceRequestMapper.toDTO(savedRequest);
    }

    @Override
    public ResourceRequestDTO updateResourceRequest(Integer requestId,
            ResourceRequestDTO resourceRequestDTO) {
    	logger.info("Updating resource request with ID: {}", requestId);

        ResourceRequest request = resourceRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Resource Request not found with id : " + requestId));

        request.setProject(resourceRequestMapper.toEntity(resourceRequestDTO).getProject());
        request.setRequiredSkills(resourceRequestMapper.toEntity(resourceRequestDTO).getRequiredSkills());
        request.setRequiredCount(resourceRequestDTO.getRequiredCount());
        request.setStatus(resourceRequestDTO.getStatus());

        ResourceRequest updatedRequest = resourceRequestRepository.save(request);
        logger.info("Resource request updated successfully.");

        return resourceRequestMapper.toDTO(updatedRequest);
    }

    @Override
    public void deleteResourceRequest(Integer requestId) {
    	logger.info("Deleting resource request with ID: {}", requestId);

        resourceRequestRepository.deleteById(requestId);
        logger.info("Resource request deleted successfully.");

    }

    @Override
    public ResourceRequestDTO getResourceRequestById(Integer requestId) {
    	logger.info("Fetching resource request with ID: {}", requestId);

        ResourceRequest request = resourceRequestRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Resource Request not found with id : " + requestId));

        return resourceRequestMapper.toDTO(request);
    }

    @Override
    public List<ResourceRequestDTO> getAllResourceRequests() {
    	logger.info("Fetching all resource requests.");

        List<ResourceRequest> requestList = resourceRequestRepository.findAll();

        List<ResourceRequestDTO> dtoList = requestList.stream()
                .map(request -> resourceRequestMapper.toDTO(request))
                .collect(Collectors.toList());

        return dtoList;
    }

}