package com.erasmProject.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.erasmProject.dto.AllocationDTO;
import com.erasmProject.entity.Allocation;

@Component
public class AllocationMapper {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private ProjectMapper projectMapper;

    public AllocationDTO toDTO(Allocation allocation) {

        if (allocation == null)
            return null;

        AllocationDTO dto = new AllocationDTO();

        dto.setAllocationId(allocation.getAllocationId());
        dto.setEmployee(employeeMapper.toDTO(allocation.getEmployee()));
        dto.setProject(projectMapper.toDTO(allocation.getProject()));
        dto.setAllocationPercentage(allocation.getAllocationPercentage());
        dto.setStatus(allocation.getStatus());

        return dto;
    }

    public Allocation toEntity(AllocationDTO dto) {

        if (dto == null)
            return null;

        Allocation allocation = new Allocation();

        allocation.setAllocationId(dto.getAllocationId());
        allocation.setEmployee(employeeMapper.toEntity(dto.getEmployee()));
        allocation.setProject(projectMapper.toEntity(dto.getProject()));
        allocation.setAllocationPercentage(dto.getAllocationPercentage());
        allocation.setStatus(dto.getStatus());

        return allocation;
    }

}