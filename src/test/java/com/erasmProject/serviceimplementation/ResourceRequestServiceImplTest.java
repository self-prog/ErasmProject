package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.ProjectDTO;
import com.erasmProject.dto.ResourceRequestDTO;
import com.erasmProject.dto.SkillDTO;
import com.erasmProject.entity.Project;
import com.erasmProject.entity.ResourceRequest;
import com.erasmProject.entity.Skill;
import com.erasmProject.enums.RequestStatus;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.ResourceRequestMapper;
import com.erasmProject.repository.ResourceRequestRepository;

@ExtendWith(MockitoExtension.class)
public class ResourceRequestServiceImplTest {

    @Mock
    private ResourceRequestRepository resourceRequestRepository;

    @Mock
    private ResourceRequestMapper resourceRequestMapper;

    @InjectMocks
    private ResourceRequestServiceImpl resourceRequestService;

    @Test
    void testSaveResourceRequest() {

        ProjectDTO projectDTO = new ProjectDTO();
        SkillDTO skillDTO = new SkillDTO();

        ResourceRequestDTO dto = new ResourceRequestDTO();
        dto.setRequestId(1);
        dto.setProject(projectDTO);
        dto.setRequiredSkills(Collections.singletonList(skillDTO));
        dto.setRequiredCount(5);
        dto.setStatus(RequestStatus.SUBMITTED);

        ResourceRequest request = new ResourceRequest();
        request.setRequestId(1);

        when(resourceRequestMapper.toEntity(dto)).thenReturn(request);
        when(resourceRequestRepository.save(request)).thenReturn(request);
        when(resourceRequestMapper.toDTO(request)).thenReturn(dto);

        ResourceRequestDTO result = resourceRequestService.saveResourceRequest(dto);

        assertEquals(1, result.getRequestId());
        assertEquals(5, result.getRequiredCount());

        verify(resourceRequestRepository).save(request);
    }

    @Test
    void testGetResourceRequestById() {

        ResourceRequest request = new ResourceRequest();
        request.setRequestId(1);

        ResourceRequestDTO dto = new ResourceRequestDTO();
        dto.setRequestId(1);

        when(resourceRequestRepository.findById(1))
                .thenReturn(Optional.of(request));

        when(resourceRequestMapper.toDTO(request))
                .thenReturn(dto);

        ResourceRequestDTO result = resourceRequestService.getResourceRequestById(1);

        assertEquals(1, result.getRequestId());
    }

    @Test
    void testGetResourceRequestById_NotFound() {

        when(resourceRequestRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> resourceRequestService.getResourceRequestById(1));
    }

    @Test
    void testUpdateResourceRequest() {

        Project project = new Project();
        Skill skill = new Skill();

        ResourceRequest existing = new ResourceRequest();
        existing.setRequestId(1);

        ResourceRequest mapped = new ResourceRequest();
        mapped.setProject(project);
        mapped.setRequiredSkills(Collections.singletonList(skill));

        ProjectDTO projectDTO = new ProjectDTO();
        SkillDTO skillDTO = new SkillDTO();

        ResourceRequestDTO dto = new ResourceRequestDTO();
        dto.setProject(projectDTO);
        dto.setRequiredSkills(Collections.singletonList(skillDTO));
        dto.setRequiredCount(10);
        dto.setStatus(RequestStatus.APPROVED);

        ResourceRequest updated = new ResourceRequest();
        updated.setRequestId(1);
        updated.setRequiredCount(10);
        updated.setStatus(RequestStatus.APPROVED);

        ResourceRequestDTO updatedDTO = new ResourceRequestDTO();
        updatedDTO.setRequestId(1);
        updatedDTO.setRequiredCount(10);
        updatedDTO.setStatus(RequestStatus.APPROVED);

        when(resourceRequestRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(resourceRequestMapper.toEntity(dto))
                .thenReturn(mapped);

        when(resourceRequestRepository.save(existing))
                .thenReturn(updated);

        when(resourceRequestMapper.toDTO(updated))
                .thenReturn(updatedDTO);

        ResourceRequestDTO result =
                resourceRequestService.updateResourceRequest(1, dto);

        assertEquals(10, result.getRequiredCount());
        assertEquals(RequestStatus.APPROVED, result.getStatus());

        verify(resourceRequestRepository).save(existing);
    }

    @Test
    void testUpdateResourceRequest_NotFound() {

        ResourceRequestDTO dto = new ResourceRequestDTO();

        when(resourceRequestRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> resourceRequestService.updateResourceRequest(1, dto));
    }

    @Test
    void testDeleteResourceRequest() {

        resourceRequestService.deleteResourceRequest(1);

        verify(resourceRequestRepository).deleteById(1);
    }

    @Test
    void testGetAllResourceRequests() {

        ResourceRequest r1 = new ResourceRequest();
        r1.setRequestId(1);

        ResourceRequest r2 = new ResourceRequest();
        r2.setRequestId(2);

        ResourceRequestDTO d1 = new ResourceRequestDTO();
        d1.setRequestId(1);

        ResourceRequestDTO d2 = new ResourceRequestDTO();
        d2.setRequestId(2);

        when(resourceRequestRepository.findAll())
                .thenReturn(Arrays.asList(r1, r2));

        when(resourceRequestMapper.toDTO(r1)).thenReturn(d1);
        when(resourceRequestMapper.toDTO(r2)).thenReturn(d2);

        List<ResourceRequestDTO> result =
                resourceRequestService.getAllResourceRequests();

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getRequestId());
        assertEquals(2, result.get(1).getRequestId());

        verify(resourceRequestRepository).findAll();
    }
}