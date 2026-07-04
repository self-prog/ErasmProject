package com.erasmProject.mapper;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.ResourceRequestDTO;
import com.erasmProject.entity.ResourceRequest;

@Component
public class ResourceRequestMapper {

    @Autowired
    private ProjectMapper projectMapper;

    @Autowired
    private SkillMapper skillMapper;

    public ResourceRequestDTO toDTO(ResourceRequest request) {

        if (request == null)
            return null;

        ResourceRequestDTO dto = new ResourceRequestDTO();

        dto.setRequestId(request.getRequestId());
        dto.setProject(projectMapper.toDTO(request.getProject()));
        dto.setRequiredSkills(
                request.getRequiredSkills()
                        .stream()
                        .map(skillMapper::toDTO)
                        .collect(Collectors.toList()));
        dto.setRequiredCount(request.getRequiredCount());
        dto.setStatus(request.getStatus());

        return dto;
    }

    public ResourceRequest toEntity(ResourceRequestDTO dto) {

        if (dto == null)
            return null;

        ResourceRequest request = new ResourceRequest();

        request.setRequestId(dto.getRequestId());
        request.setProject(projectMapper.toEntity(dto.getProject()));
        request.setRequiredSkills(
                dto.getRequiredSkills()
                        .stream()
                        .map(skillMapper::toEntity)
                        .collect(Collectors.toList()));
        request.setRequiredCount(dto.getRequiredCount());
        request.setStatus(dto.getStatus());

        return request;
    }

}