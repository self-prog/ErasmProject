package com.erasmProject.serviceimplementation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasmProject.dto.AllocationDTO;
import com.erasmProject.entity.Allocation;
import com.erasmProject.entity.Employee;
import com.erasmProject.entity.Project;
import com.erasmProject.enums.AllocationStatus;
import com.erasmProject.exception.ResourceNotFoundException;
import com.erasmProject.mapper.AllocationMapper;
import com.erasmProject.repository.AllocationRepository;

@ExtendWith(MockitoExtension.class)
public class AllocationServiceImplTest {

    @Mock
    private AllocationRepository allocationRepository;

    @Mock
    private AllocationMapper allocationMapper;

    @InjectMocks
    private AllocationServiceImpl allocationService;

    @Test
    void testSaveAllocation() {

        AllocationDTO dto = new AllocationDTO();
        dto.setAllocationId(1);
        dto.setAllocationPercentage(100);
        dto.setStatus(AllocationStatus.ALLOCATED);

        Allocation allocation = new Allocation();
        allocation.setAllocationId(1);

        when(allocationMapper.toEntity(dto)).thenReturn(allocation);
        when(allocationRepository.save(allocation)).thenReturn(allocation);
        when(allocationMapper.toDTO(allocation)).thenReturn(dto);

        AllocationDTO result = allocationService.saveAllocation(dto);

        assertEquals(1, result.getAllocationId());
        assertEquals(100, result.getAllocationPercentage());

        verify(allocationRepository).save(allocation);
    }

    @Test
    void testGetAllocationById() {

        Allocation allocation = new Allocation();
        allocation.setAllocationId(1);

        AllocationDTO dto = new AllocationDTO();
        dto.setAllocationId(1);

        when(allocationRepository.findById(1))
                .thenReturn(Optional.of(allocation));

        when(allocationMapper.toDTO(allocation))
                .thenReturn(dto);

        AllocationDTO result = allocationService.getAllocationById(1);

        assertEquals(1, result.getAllocationId());
    }

    @Test
    void testGetAllocationById_NotFound() {

        when(allocationRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> allocationService.getAllocationById(1));
    }

    @Test
    void testUpdateAllocation() {

        Employee employee = new Employee();
        Project project = new Project();

        Allocation existing = new Allocation();
        existing.setAllocationId(1);

        Allocation mapped = new Allocation();
        mapped.setEmployee(employee);
        mapped.setProject(project);

        AllocationDTO dto = new AllocationDTO();
        dto.setAllocationPercentage(75);
        dto.setStatus(AllocationStatus.ALLOCATED);

        Allocation updated = new Allocation();
        updated.setAllocationId(1);
        updated.setAllocationPercentage(75);
        updated.setStatus(AllocationStatus.ALLOCATED);

        AllocationDTO updatedDTO = new AllocationDTO();
        updatedDTO.setAllocationId(1);
        updatedDTO.setAllocationPercentage(75);
        updatedDTO.setStatus(AllocationStatus.ALLOCATED);

        when(allocationRepository.findById(1))
                .thenReturn(Optional.of(existing));

        when(allocationMapper.toEntity(dto))
                .thenReturn(mapped);

        when(allocationRepository.save(existing))
                .thenReturn(updated);

        when(allocationMapper.toDTO(updated))
                .thenReturn(updatedDTO);

        AllocationDTO result = allocationService.updateAllocation(1, dto);

        assertEquals(75, result.getAllocationPercentage());
        assertEquals(AllocationStatus.ALLOCATED, result.getStatus());

        verify(allocationRepository).save(existing);
    }

    @Test
    void testUpdateAllocation_NotFound() {

        AllocationDTO dto = new AllocationDTO();

        when(allocationRepository.findById(1))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> allocationService.updateAllocation(1, dto));
    }

    @Test
    void testDeleteAllocation() {

        allocationService.deleteAllocation(1);

        verify(allocationRepository).deleteById(1);
    }

    @Test
    void testGetAllAllocations() {

        Allocation a1 = new Allocation();
        a1.setAllocationId(1);

        Allocation a2 = new Allocation();
        a2.setAllocationId(2);

        AllocationDTO d1 = new AllocationDTO();
        d1.setAllocationId(1);

        AllocationDTO d2 = new AllocationDTO();
        d2.setAllocationId(2);

        when(allocationRepository.findAll())
                .thenReturn(Arrays.asList(a1, a2));

        when(allocationMapper.toDTO(a1)).thenReturn(d1);
        when(allocationMapper.toDTO(a2)).thenReturn(d2);

        List<AllocationDTO> result = allocationService.getAllAllocations();

        assertEquals(2, result.size());
        assertEquals(1, result.get(0).getAllocationId());
        assertEquals(2, result.get(1).getAllocationId());

        verify(allocationRepository).findAll();
    }
}